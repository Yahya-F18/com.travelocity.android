package ek3;

import aj3.InterfaceC1146k;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* compiled from: InstantSerializer.java */
/* renamed from: ek3.e */
/* loaded from: classes10.dex */
public class C25002e extends AbstractC25003f<Instant> {

    /* renamed from: n */
    public static final C25002e f89928n = new C25002e();
    private static final long serialVersionUID = 1;

    public C25002e() {
        super(Instant.class, new ToLongFunction() { // from class: ek3.b
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((Instant) obj).toEpochMilli();
            }
        }, new ToLongFunction() { // from class: ek3.c
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((Instant) obj).getEpochSecond();
            }
        }, new ToIntFunction() { // from class: ek3.d
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((Instant) obj).getNano();
            }
        }, null);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: C */
    public AbstractC25004g<?> mo74315C(Boolean bool, Boolean bool2) {
        return new C25002e(this, this.f89933f, bool2, this.f89935h);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: D */
    public AbstractC25004g<Instant> mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        return new C25002e(this, bool, dateTimeFormatter);
    }

    public C25002e(C25002e c25002e, Boolean bool, DateTimeFormatter dateTimeFormatter) {
        this(c25002e, bool, null, dateTimeFormatter);
    }

    public C25002e(C25002e c25002e, Boolean bool, Boolean bool2, DateTimeFormatter dateTimeFormatter) {
        super(c25002e, bool, bool2, dateTimeFormatter);
    }
}
