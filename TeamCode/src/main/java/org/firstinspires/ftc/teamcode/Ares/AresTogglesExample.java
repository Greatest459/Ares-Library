package org.firstinspires.ftc.teamcode;

import com.EmirSeyt.AresToggles.core.Toggles;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp
public class AresTogglesExample extends OpMode {
    Toggles toggles = new Toggles(); // Creating the toggles object
    double power;

    StraightHoopla seperateClass = new StraightHoopla();
    Toggles toggles2 = new Toggles();

    // Method used when the toggle state is on
    public void runMotor() {
        DcMotor foo = null; // placeholder, pretend this is a fully initialized DcMotor

        foo.setPower(this.power);
    }

    // Currently there are two toggle modes, OneShot and Continous.
    // OneShot is for simple actions you only want to happen once, for example if you use .setPower on your intake motors to 1
    // it will only run once until you press the toggle again. AresToggles' architecture makes this superior as if you simply set
    // a boolean to track the on and off state, you will be setting the motor on and off hundreds of times a second

    // Continuous is for actions that need to be repeated while they are on, for example if you have a flywheel that needs its power
    // set to a different value every tick
    public void init() {
        toggles.Mode(Toggles.ToggleTypes.Continuous); // Define toggle mode
    // Current list of modes, you may view the updated list by iterating over all elements in Toggles.ToggleTypes and adding them to telemetry
    //  OneShot, // Runs once on state change
    //  Continuous, // Runs repeatedly in the ON state, does not run on the OFF state
    //  Debounce, // When toggle switches states, it ignores inputs for 300ms. Same logic for ON and OFF
    //  DebounceContinuous, // When toggle switches states, it ignores inputs for 300ms. Runs repeatedly in the ON state, does not run on the OFF state
    }

    @Override
    public void loop() { // IMPORTANT: depending on your case, you probably want to use .Set within the init() method
        this.power = 1000.0; // placeholder, assume this value changes every tick
        toggles.Set(this::runMotor); // This is how you pass in your created method

        boolean rightTriggerPressed = gamepad1.right_trigger_pressed; //we use this to check the state
        toggles.updateState(rightTriggerPressed); //checking if state should update

        toggles2.Set(seperateClass::OutsideClassMethod); //to call a method within another class/object
        //you need a reference to the object and replace 'this' with the object reference

        //note that you probably shouldn't re-set the same toggle object for 2 methods
        toggles2.Set(() -> seperateClass.CallingMethodWithInputs(10));
        // instead of packaging the

    }
}

// outside class; you do NOT use "this::" for methods within here
class StraightHoopla {
    public double OutsideClassMethod() {
        return 1.0;
    }

    public int CallingMethodWithInputs(int foo) {
        foo += 5;
        return foo;
    }
}