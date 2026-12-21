package com.EmirSeyt.AresToggles.core;

public class Toggles {
    private ToggleTypes toggleType;
    private Runnable userFunction;
    private boolean prevState = false;

    public String Mode(ToggleTypes InputToggleType)  {
        boolean validType = false;

        for (ToggleTypes toggleType : ToggleTypes.values()) {
            if (toggleType == InputToggleType) {
                validType = true;
            }
        }

        if (validType) {
            this.toggleType = InputToggleType;
            return "VALID";
        }
        else {
            this.toggleType = InputToggleType;
            return "ERROR";
        }
    }

    public void Set(Runnable methodToRun){ // sets what logic should run
        this.userFunction = methodToRun;
    }

    public void updateState(boolean state) {
        if (toggleType == ToggleTypes.OneShot) {
            if (state && !prevState && userFunction != null) {
                userFunction.run();
            }

            prevState = state;
        }
        else if (toggleType == ToggleTypes.Continuous) {
            if (state && userFunction != null) {
                userFunction.run();
            }
        }
    }
}