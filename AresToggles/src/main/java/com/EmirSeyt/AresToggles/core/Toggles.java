package com.EmirSeyt.AresToggles.core;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Toggles {

    public enum ToggleTypes {
        OneShot, // Runs once on state change
        Continuous, // Runs repeatedly in the ON state, does not run on the OFF state
    }

    private ToggleTypes toggleType;
    private Runnable methodWhenON = null;
    private Runnable methodWhenOFF = null;
    private boolean prevState = false;
    private boolean debounceON = false;
    private double debounceTime = 300; // ms
    private final ElapsedTime debounceTimer = new ElapsedTime();
    private boolean debouncePress = true; // Lets the very first press fire immediately


    private boolean isOn = false;

    public void Mode(ToggleTypes InputToggleType)  { // set which toggle type user wants
        boolean validType = false;

        for (ToggleTypes toggleType : ToggleTypes.values()) {
            if (toggleType == InputToggleType) {
                validType = true;
            }
        }

        if (validType) {
            this.toggleType = InputToggleType;
        }
    }

    public void Set(Runnable methodToRun){ // sets what logic should run
        this.methodWhenON = methodToRun;
    }

    public void Set(Runnable userMethodWhenON, Runnable userMethodWhenOFF){ // alt inputs option
        this.methodWhenON = userMethodWhenON;
        this.methodWhenOFF = userMethodWhenOFF;
    }

    public void addDebounce(double sleepTime) {
        debounceON = true;
        debounceTime = sleepTime;
    }

    public void addDebounce() { // defaults to 300 ms if user does not define
        debounceON = true;
    }

    public void updateState(boolean pressed) { // method should be called where you want logic to run
        boolean cooldownDone = debouncePress || debounceTimer.milliseconds() >= debounceTime;

        if (debounceON) {
            if (pressed && !prevState && cooldownDone) {
                isOn = !isOn;
                debouncePress = false;
                debounceTimer.reset();

                if (toggleType == ToggleTypes.OneShot) {
                    if (isOn && methodWhenON != null) {
                        methodWhenON.run();
                    } else if (!isOn && methodWhenOFF != null) {
                        methodWhenOFF.run();
                    } else if (!isOn && methodWhenON != null) {
                        methodWhenON.run();
                    }
                }
            }

            if (toggleType == ToggleTypes.Continuous) {
                if (isOn && methodWhenON != null) {
                    methodWhenON.run();
                } else if (!isOn && methodWhenOFF != null) {
                    methodWhenOFF.run();
                }
            }

            // prevPressed for the next loop - used for OneShot
            prevState = pressed;


        }
        else {

            if (pressed && !prevState) {
                isOn = !isOn;

                if (toggleType == ToggleTypes.OneShot) {
                    if (isOn && methodWhenON != null) {
                        methodWhenON.run();
                    } else if (!isOn && methodWhenOFF != null) {
                        methodWhenOFF.run();
                    } else if (!isOn && methodWhenON != null) {
                        methodWhenON.run();
                    }
                }
            }

            if (toggleType == ToggleTypes.Continuous) {
                if (isOn && methodWhenON != null) {
                    methodWhenON.run();
                } else if (!isOn && methodWhenOFF != null) {
                    methodWhenOFF.run();
                }
            }

            // prevPressed for the next loop - used for OneShot
            prevState = pressed;
        }
    }

    public boolean isOnBoolean() {
        return isOn;
    }
}