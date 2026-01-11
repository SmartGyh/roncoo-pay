package com.roncoo.pay.common.core.statusMachine;

import java.util.HashMap;
import java.util.Map;

public class StatusMachine<S extends BaseStatus, E extends BaseEvent> {
    private final Map<StatusEventPair<S, E>, S> statusMachineMap = new HashMap<>();

    public void accept(S sourceStatus, E event, S targetStatus) {
        statusMachineMap.put(new StatusEventPair<>(sourceStatus, event), targetStatus);
    }

    public S getTargetStatus(S sourceStatus, E event) {
        return statusMachineMap.get(new StatusEventPair<>(sourceStatus, event));
    }
}
