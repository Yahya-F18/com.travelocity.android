package pg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SecureFormField.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lpg1/a;", "", "<init>", "()V", "", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "()Z", "b", "(Z)V", "validateOnValueChange", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pg1.a */
/* loaded from: classes17.dex */
public abstract class AbstractC60026a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 validateOnValueChange = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final boolean m187487a() {
        return ((Boolean) this.validateOnValueChange.getValue()).booleanValue();
    }

    /* renamed from: b */
    public final void m187488b(boolean z14) {
        this.validateOnValueChange.setValue(Boolean.valueOf(z14));
    }
}
