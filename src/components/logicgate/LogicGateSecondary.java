package components.logicgate;

/**
 * Layered implementations of secondary methods for {@code LogicGate}.
 */
public abstract class LogicGateSecondary implements LogicGate {
    /**
     * Returns the output signal based on the current signal inputs and gate
     * type.
     *
     * @return the value
     * @ensures output = evaluation of {@code this} gate's inputs and type
     */
    @Override
    public Signal output() {
        Signal out = Signal.LOW;
        switch (this.gateType()) {
            case AND: {
                if (this.signalA() == Signal.HIGH
                        && this.signalB() == Signal.HIGH) {
                    out = Signal.HIGH;
                }
                break;
            }
            case OR: {
                if (this.signalA() == Signal.HIGH
                        || this.signalB() == Signal.HIGH) {
                    out = Signal.HIGH;
                }
                break;
            }
            case NOT: {
                if (this.signalA() == Signal.LOW) {
                    out = Signal.HIGH;
                }
                break;
            }
            case XOR: {
                if (this.signalA() != this.signalB()) {
                    out = Signal.HIGH;
                }
                break;
            }
            case NAND: {
                if (!(this.signalA() == Signal.HIGH
                        && this.signalB() == Signal.HIGH)) {
                    out = Signal.HIGH;
                }
                break;
            }
            case NOR: {
                if (this.signalA() == Signal.LOW
                        && this.signalB() == Signal.LOW) {
                    out = Signal.HIGH;
                }
                break;
            }
            case XNOR: {
                if (this.signalA() == this.signalB()) {
                    out = Signal.HIGH;
                }
                break;
            }
            default: {
                //this shouldnt happen
                break;
            }
        }
        return out;
    }

    /**
     * Changes the value of {@code SignalA}.
     *
     * @param signalA
     *            the {@code signal} whose value is to be changed
     */
    @Override
    public void changeInputA(Signal signalA) {
        assert signalA != null : "Violation of signalA is not null";
        if (this.gateType() == GateType.NOT) {
            this.setInput(signalA);
        } else {
            this.setInput(signalA, this.signalB());
        }
    }

    /**
     * Changes the value of {@code SignalB}.
     *
     * @param signalB
     *            the {@code signal} whose value is to be changed
     */
    @Override
    public void changeInputB(Signal signalB) {
        assert signalB != null : "Violation of signalB is not null";
        assert this.gateType() != GateType.NOT;
        this.setInput(this.signalA(), signalB);
    }

    /**
     * Reports whether {@code this} is HIGH.
     *
     * @return true iff {@code this} is HIGH
     */
    @Override
    public boolean isOutputHigh() {
        return this.output() == Signal.HIGH;
    }

    /**
     * Returns a string representation of a logic gate.
     *
     * @return the string representation
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result.append(this.gateType());
        result.append("(");
        result.append(this.signalA());

        if (this.gateType() != GateType.NOT) {
            result.append(", ");
            result.append(this.signalB());
        }

        result.append(") = ");
        result.append(this.output());

        return result.toString();
    }

    /**
     * Determines whether another object is equal to a logic gate.
     *
     * @param obj
     *            the object to compare
     * @return true iff obj is a logic gate with the same gate type and signals
     */
    @Override
    public boolean equals(Object obj) {
        boolean isEqual = false;

        if (obj instanceof LogicGate) {
            LogicGate otherGate = (LogicGate) obj;

            isEqual = this.gateType() == otherGate.gateType()
                    && this.signalA() == otherGate.signalA()
                    && this.signalB() == otherGate.signalB();
        }

        return isEqual;
    }

    /**
     * Returns the hash code of a logic gate.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        int result = this.gateType().hashCode();

        result = result + this.signalA().hashCode();
        result = result + this.signalB().hashCode();

        return result;
    }
}
