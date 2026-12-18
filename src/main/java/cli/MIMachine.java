package cli;

import enviroment.Enviroment;
import enviroment.EventListener;
import enviroment.MachineEvent;
import simulator.Command;
import simulator.Halt;

class MIMachine implements IMachine, EventListener {
    private boolean halted;

    @Override
    public boolean hasHalted() {
        return halted;
    }

    @Override
    public Command executeNext() {
        Enviroment.eventListener = this;
        if (!hasHalted()) {
            Command next = Enviroment.readNextCommand();
            next.run();
            if (next instanceof Halt) {
                halted = true;
            }
            return next;
        }
        return null;
    }

    @Override
    public void machineEvent(MachineEvent event) {
        System.err.println(event.message);
        if (event.kind == MachineEvent.Kind.ERROR) {
            halted = true;
        }
    }
}

