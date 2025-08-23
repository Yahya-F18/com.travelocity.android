package tk0;

import com.expedia.bookings.androidcommon.checkout.CheckoutFlow;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorReason.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltk0/e0;", "Ltk0/z;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.e0 */
/* loaded from: classes17.dex */
public final /* data */ class C72867e0 extends AbstractC72893z {

    /* renamed from: d */
    @NotNull
    public static final C72867e0 f293961d = new C72867e0();

    public C72867e0() {
        super("SessionIdentifierMissing", CheckoutFlow.PAGE_LOAD, null, 4, null);
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof C72867e0);
    }

    public int hashCode() {
        return 1540173570;
    }

    @NotNull
    public String toString() {
        return "SessionIdentifierMissing";
    }
}
