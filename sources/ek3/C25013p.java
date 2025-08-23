package ek3;

import aj3.InterfaceC1146k;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* compiled from: OffsetDateTimeSerializer.java */
/* renamed from: ek3.p */
/* loaded from: classes10.dex */
public class C25013p extends AbstractC25003f<OffsetDateTime> {

    /* renamed from: n */
    public static final C25013p f89942n = new C25013p();
    private static final long serialVersionUID = 1;

    public C25013p() {
        super(OffsetDateTime.class, new ToLongFunction() { // from class: ek3.m
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((OffsetDateTime) obj).toInstant().toEpochMilli();
            }
        }, new ToLongFunction() { // from class: ek3.n
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((OffsetDateTime) obj).toEpochSecond();
            }
        }, new ToIntFunction() { // from class: ek3.o
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((OffsetDateTime) obj).getNano();
            }
        }, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: C */
    public AbstractC25004g<?> mo74315C(Boolean bool, Boolean bool2) {
        return new C25013p(this, this.f89933f, bool2, this.f89935h);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: D */
    public AbstractC25004g<?> mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        return new C25013p(this, bool, dateTimeFormatter);
    }

    public C25013p(C25013p c25013p, Boolean bool, DateTimeFormatter dateTimeFormatter) {
        this(c25013p, bool, null, dateTimeFormatter);
    }

    public C25013p(C25013p c25013p, Boolean bool, Boolean bool2, DateTimeFormatter dateTimeFormatter) {
        super(c25013p, bool, bool2, dateTimeFormatter);
    }
}
