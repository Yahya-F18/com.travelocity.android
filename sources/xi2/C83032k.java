package xi2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vi2.AbstractC77828a;

/* compiled from: FieldModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJO\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lxi2/k;", "Lxi2/e;", "", "isFocused", "isRequired", "", "requiredErrorMessage", "Lvi2/a;", "validationResult", "value", "Lxi2/l;", "travelerSelectorData", "<init>", "(ZZLjava/lang/String;Lvi2/a;Ljava/lang/String;Lxi2/l;)V", "j", "(ZZLjava/lang/String;Lvi2/a;Ljava/lang/String;Lxi2/l;)Lxi2/k;", "i", "()Lvi2/a;", "e", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "Lxi2/l;", "l", "()Lxi2/l;", "n", "(Lxi2/l;)V", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi2.k */
/* loaded from: classes2.dex */
public final class C83032k extends AbstractC83026e {

    /* renamed from: e, reason: from kotlin metadata */
    public String value;

    /* renamed from: f, reason: from kotlin metadata */
    public TravelerSelectorData travelerSelectorData;

    public C83032k() {
        this(false, false, null, null, null, null, 63, null);
    }

    /* renamed from: k */
    public static /* synthetic */ C83032k m262151k(C83032k c83032k, boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, String str2, TravelerSelectorData travelerSelectorData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = c83032k.getIsFocused();
        }
        if ((i14 & 2) != 0) {
            z15 = c83032k.getIsRequired();
        }
        if ((i14 & 4) != 0) {
            str = c83032k.getRequiredErrorMessage();
        }
        if ((i14 & 8) != 0) {
            abstractC77828a = c83032k.getValidationResult();
        }
        if ((i14 & 16) != 0) {
            str2 = c83032k.value;
        }
        if ((i14 & 32) != 0) {
            travelerSelectorData = c83032k.travelerSelectorData;
        }
        String str3 = str2;
        TravelerSelectorData travelerSelectorData2 = travelerSelectorData;
        return c83032k.m262153j(z14, z15, str, abstractC77828a, str3, travelerSelectorData2);
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC77828a m262152i() {
        return (getIsRequired() && this.travelerSelectorData == null) ? new AbstractC77828a.a(getRequiredErrorMessage()) : AbstractC77828a.b.f318845a;
    }

    @NotNull
    /* renamed from: j */
    public final C83032k m262153j(boolean isFocused, boolean isRequired, @NotNull String requiredErrorMessage, AbstractC77828a validationResult, String value, TravelerSelectorData travelerSelectorData) {
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        return new C83032k(isFocused, isRequired, requiredErrorMessage, validationResult, value, travelerSelectorData);
    }

    /* renamed from: l, reason: from getter */
    public final TravelerSelectorData getTravelerSelectorData() {
        return this.travelerSelectorData;
    }

    /* renamed from: m, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: n */
    public final void m262156n(TravelerSelectorData travelerSelectorData) {
        this.travelerSelectorData = travelerSelectorData;
    }

    /* renamed from: o */
    public final void m262157o(String str) {
        this.value = str;
    }

    public /* synthetic */ C83032k(boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, String str2, TravelerSelectorData travelerSelectorData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? null : abstractC77828a, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? null : travelerSelectorData);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C83032k(boolean z14, boolean z15, @NotNull String requiredErrorMessage, AbstractC77828a abstractC77828a, String str, TravelerSelectorData travelerSelectorData) {
        super(z14, z15, requiredErrorMessage, abstractC77828a, null);
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        this.value = str;
        this.travelerSelectorData = travelerSelectorData;
    }
}
