package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001d\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u001e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,¨\u0006-"}, m122960d2 = {"Ljm1/f;", "Lvj0/c;", "", "", "topic", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "Ljm1/b;", "Ljm1/c;", "Ljm1/h;", "Ljm1/m;", "Ljm1/o;", "Ljm1/p;", "Ljm1/r;", "Ljm1/s;", "Ljm1/v;", "Ljm1/p0;", "Ljm1/q0;", "Ljm1/r0;", "Ljm1/t0;", "Ljm1/u0;", "Ljm1/v0;", "Ljm1/w0;", "Ljm1/x0;", "Ljm1/y0;", "Ljm1/z0;", "Ljm1/a1;", "Ljm1/b1;", "Ljm1/c1;", "Ljm1/i1;", "Ljm1/k1;", "Ljm1/m1;", "Ljm1/p1;", "Ljm1/r1;", "Ljm1/s1;", "Ljm1/t1;", "Ljm1/v1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.f */
/* loaded from: classes18.dex */
public abstract class AbstractC37224f implements InterfaceC77834c<String, Object> {

    /* renamed from: c */
    public static final int f143070c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String topic;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object payload;

    public /* synthetic */ AbstractC37224f(String str, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, obj);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTopic() {
        return this.topic;
    }

    @Override // vj0.InterfaceC77834c
    public Object getPayload() {
        return this.payload;
    }

    public AbstractC37224f(String str, Object obj) {
        this.topic = str;
        this.payload = obj;
    }
}
