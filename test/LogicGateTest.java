import static org.junit.Assert.assertEquals

import org.junit.Test;

import components.logicgate.LogicGate;
import components.logicgate.LogicGateKernel.GateType;
import components.logicgate.LogicGateKernel.Signal;

/**
 * JUnit test fixture for {@code LogicGate}'s constructors and kernel methods.
 *
 * @author Mikhail Beard
 *
 */
public abstract class LogicGateTest {

    /**
     * Invokes the appropriate {@code LogicGate} constructor for the
     * implementation under test and returns the result.
     *
     * @return the new logic gate
     * @ensures
     */
    protected abstract LogicGate constructorTest();

    /**
     * Invokes the appropriate {@code LogicGate} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new logic gate
     * @ensures
     */
    protected abstract LogicGate constructorRef();

    /**
     * Creates and returns a {@code LogicGate} of the implementation under test
     * type with the given entries.
     *
     * @param args
     *            the parameters for the Logic Gate
     * @return the constructed set
     * @ensures createFromArgsTest = [entries in args]
     */
    private LogicGate createFromArgsTest(GateType gateType, Signal... args) {
        LogicGate lg = this.constructorTest();
        if (gateType == GateType.NOT) {
            lg.setInput(args[0]);
        } else {
            lg.setInput(args[0], args[1]);
        }
        return lg;
    }

    /**
     * Test for AND.
     */
    @Test
    public void testAndBothSignalsHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.AND);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.AND);
        lRef.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testAndBothSignalsLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.AND);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.AND);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testAndSignalAHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.AND);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.AND);
        lRef.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testAndSignalBHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.AND);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.AND);
        lRef.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test for OR.
     */
    @Test
    public void testORBothSignalsHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.OR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.OR);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testORBothSignalsLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.OR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.OR);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testORSignalAHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.OR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.OR);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testORSignalBHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.OR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.OR);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test for NOT.
     */
    @Test
    public void testNotSignalHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NOT);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NOT);
        lRef.setInput(Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testNotSignalLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NOT);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NOT);
        lRef.setInput(Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test for XOR.
     */
    @Test
    public void testXORBothSignalsHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XOR);
        lRef.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testXORBothSignalsLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XOR);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testXORSignalAHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XOR);
        lRef.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testNANDSignalBHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XOR);
        lRef.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test for NAND.
     */
    @Test
    public void testNANDBothSignalsHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NAND);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NAND);
        lRef.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testNANDBothSignalsLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NAND);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NAND);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testNANDSignalAHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XOR);
        lRef.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testNANDSignalBHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NAND);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NAND);
        lRef.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test for NOR.
     */
    @Test
    public void testNORBothSignalsHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NOR);
        lRef.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testNORBothSignalsLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NOR);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testNORSignalAHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NOR);
        lRef.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testNORSignalBHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NOR);
        lRef.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test for XNOR.
     */
    @Test
    public void testXNORBothSignalsHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XNOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XNOR);
        lRef.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testXNORBothSignalsLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XNOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XNOR);
        lRef.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testXNORSignalAHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XNOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XNOR);
        lRef.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testXNORSignalBHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.XNOR);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.XNOR);
        lRef.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.output());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test for changeInputA.
     */
    @Test
    public void testChangeInputALowToHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.AND);
        lTest.setInput(Signal.LOW, Signal.LOW);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.AND);
        lRef.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.changeInputA(Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.signalA());
        assertEquals(Signal.LOW, lTest.signalB());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testChangeInputAHighToLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.AND);
        lTest.setInput(Signal.HIGH, Signal.HIGH);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.AND);
        lRef.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.changeInputA(Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.signalA());
        assertEquals(Signal.HIGH, lTest.signalB());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testChangeInputAOnNotGate() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NOT);
        lTest.setInput(Signal.LOW);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NOT);
        lRef.setInput(Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.changeInputA(Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.signalA());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test for changeInputB.
     */
    @Test
    public void testChangeInputBLowToHigh() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.AND);
        lTest.setInput(Signal.LOW, Signal.LOW);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.AND);
        lRef.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test
         */
        lTest.changeInputB(Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.signalB());
        assertEquals(Signal.LOW, lTest.signalA());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testChangeInputBHighToLow() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.AND);
        lTest.setInput(Signal.HIGH, Signal.HIGH);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.AND);
        lRef.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.changeInputB(Signal.LOW);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.LOW, lTest.signalB());
        assertEquals(Signal.HIGH, lTest.signalA());
        assertEquals(lRef.output(), lTest.output());
    }

    @Test
    public void testChangeInputBOnNotGate() {
        /*
         * Set up variables
         */
        LogicGate lTest = this.constructorTest();
        lTest.setGateType(GateType.NOT);
        lTest.setInput(Signal.LOW);
        LogicGate lRef = this.constructorRef();
        lRef.setGateType(GateType.NOT);
        lRef.setInput(Signal.HIGH);
        /*
         * Call method under test
         */
        lTest.changeInputB(Signal.HIGH);
        /*
         * Assert that the values of variables match expectations
         */
        assertEquals(Signal.HIGH, lTest.signalB());
        assertEquals(lRef.output(), lTest.output());
    }

    /**
     * Test isOutputHigh
     */
    @Test
    public void testIsOutputHighAndTrue() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.AND);
        gate.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertTrue(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighAndFalse() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.AND);
        gate.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertFalse(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighOrTrue() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.OR);
        gate.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertTrue(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighOrFalse() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.OR);
        gate.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertFalse(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighNotTrue() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.NOT);
        gate.setInput(Signal.LOW);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertTrue(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighNotFalse() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.NOT);
        gate.setInput(Signal.HIGH);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertFalse(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighXorTrue() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.XOR);
        gate.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertTrue(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighXorFalse() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.XOR);
        gate.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertFalse(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighNandTrue() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.NAND);
        gate.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertTrue(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighNandFalse() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.NAND);
        gate.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertFalse(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighNorTrue() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.NOR);
        gate.setInput(Signal.LOW, Signal.LOW);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertTrue(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighNorFalse() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.NOR);
        gate.setInput(Signal.LOW, Signal.HIGH);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertFalse(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighXnor() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.XNOR);
        gate.setInput(Signal.HIGH, Signal.HIGH);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertTrue(gate.isOutputHigh());
    }

    @Test
    public void testIsOutputHighXnorFalse() {
        /*
         * Set up variables
         */
        LogicGate gate = this.constructorTest();
        gate.setGateType(GateType.XNOR);
        gate.setInput(Signal.HIGH, Signal.LOW);
        /*
         * Call method under test Assert that the values of variables match
         * expectations
         */
        assertFalse(gate.isOutputHigh());
    }
}
