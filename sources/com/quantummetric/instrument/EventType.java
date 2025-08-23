package com.quantummetric.instrument;

import com.quantummetric.instrument.internal.C19991dc;
import com.quantummetric.instrument.internal.C19999dk;

/* loaded from: classes11.dex */
public final class EventType extends C19991dc {
    public static final EventType Conversion = new EventType(1);
    public static final EventType Login = new EventType(2);
    public static final EventType EmailAddress = new EventType(4);
    public static final EventType FirstName = new EventType(8);
    public static final EventType LastName = new EventType(16);
    public static final EventType CartValue = new EventType(64);
    public static final EventType ABNSegment = new EventType(128);
    public static final EventType Encrypted = new EventType(C19999dk.f67596b.getFlag());

    private EventType(int i14) {
        super(i14);
    }
}
