package com.bookerthegeek.badrealms;

public enum SigningMode {
    ALWAYS, NEVER, PROMPT, ON_DEMAND;

    public boolean allowsSigning(boolean enforced) {
        // Accepting a prompt saves ALWAYS. A pending or dismissed prompt is unsigned.
        return this == ALWAYS || (this == ON_DEMAND && enforced);
    }
}
