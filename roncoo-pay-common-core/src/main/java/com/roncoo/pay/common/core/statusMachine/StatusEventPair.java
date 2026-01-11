package com.roncoo.pay.common.core.statusMachine;

import java.util.Objects;

public class StatusEventPair<S extends BaseStatus, E extends BaseEvent> {
    private final S status;
    private final E event;

    public StatusEventPair(S status, E event) {
        this.status = status;
        this.event = event;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof StatusEventPair) {
            StatusEventPair<S, E> other = (StatusEventPair<S, E>) obj;
            return status.equals(other.status) && event.equals(other.event);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, event);
    }
}
