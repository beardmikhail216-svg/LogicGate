package components.logicgate;

/**
 * {@code LogicGate} enhanced with secondary methods.
 */
public interface LogicGate extends LogicGateKernel {

    /**
     * Returns the output signal based on the current signal inputs and gate
     * type.
     *
     * @return the value
     * @ensures result = the output signal determined by this.gateType,
     *          this.signalA, and this.signalB
     */
    Signal output();

    /**
     * Changes the value of {@code SignalA}.
     *
     * @param signalA
     *            the {@code signal} whose value is to be changed
     * @requires signalA != null
     * @updates this
     * @ensures this.signalA = signalA and this.signalB = #this.signalB
     */
    void changeInputA(Signal signalA);

    /**
     * Changes the value of {@code SignalB}.
     *
     * @param signalB
     *            the {@code signal} whose value is to be changed
     * @requires signalB != null and this.gateType != NOT
     * @updates this
     * @ensures this.signalA = #signalA and this.signalB = signalB
     */
    void changeInputB(Signal signalB);

    /**
     * Reports whether the output of {@code this}'s gate is HIGH.
     *
     * @return true iff the output of {@code this}'s gate is HIGH
     * @ensures result = this.output() == Signal.HIGH
     */
    boolean isOutputHigh();

}
