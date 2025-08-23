package xi2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vi2.AbstractC77828a;

/* compiled from: FieldModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJO\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lxi2/c;", "Lxi2/e;", "", "isFocused", "isRequired", "", "requiredErrorMessage", "Lvi2/a;", "validationResult", "value", "Ljava/time/LocalDate;", "date", "<init>", "(ZZLjava/lang/String;Lvi2/a;Ljava/lang/String;Ljava/time/LocalDate;)V", "j", "(ZZLjava/lang/String;Lvi2/a;Ljava/lang/String;Ljava/time/LocalDate;)Lxi2/c;", "i", "()Lvi2/a;", "e", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "Ljava/time/LocalDate;", "l", "()Ljava/time/LocalDate;", "n", "(Ljava/time/LocalDate;)V", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi2.c */
/* loaded from: classes2.dex */
public final class C83024c extends AbstractC83026e {

    /* renamed from: e, reason: from kotlin metadata */
    public String value;

    /* renamed from: f, reason: from kotlin metadata */
    public LocalDate date;

    public C83024c() {
        this(false, false, null, null, null, null, 63, null);
    }

    /* renamed from: k */
    public static /* synthetic */ C83024c m262122k(C83024c c83024c, boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, String str2, LocalDate localDate, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = c83024c.getIsFocused();
        }
        if ((i14 & 2) != 0) {
            z15 = c83024c.getIsRequired();
        }
        if ((i14 & 4) != 0) {
            str = c83024c.getRequiredErrorMessage();
        }
        if ((i14 & 8) != 0) {
            abstractC77828a = c83024c.getValidationResult();
        }
        if ((i14 & 16) != 0) {
            str2 = c83024c.value;
        }
        if ((i14 & 32) != 0) {
            localDate = c83024c.date;
        }
        String str3 = str2;
        LocalDate localDate2 = localDate;
        return c83024c.m262124j(z14, z15, str, abstractC77828a, str3, localDate2);
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC77828a m262123i() {
        return (getIsRequired() && this.date == null) ? new AbstractC77828a.a(getRequiredErrorMessage()) : AbstractC77828a.b.f318845a;
    }

    @NotNull
    /* renamed from: j */
    public final C83024c m262124j(boolean isFocused, boolean isRequired, @NotNull String requiredErrorMessage, AbstractC77828a validationResult, String value, LocalDate date) {
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        return new C83024c(isFocused, isRequired, requiredErrorMessage, validationResult, value, date);
    }

    /* renamed from: l, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    /* renamed from: m, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: n */
    public final void m262127n(LocalDate localDate) {
        this.date = localDate;
    }

    /* renamed from: o */
    public final void m262128o(String str) {
        this.value = str;
    }

    public /* synthetic */ C83024c(boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, String str2, LocalDate localDate, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? null : abstractC77828a, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? null : localDate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C83024c(boolean z14, boolean z15, @NotNull String requiredErrorMessage, AbstractC77828a abstractC77828a, String str, LocalDate localDate) {
        super(z14, z15, requiredErrorMessage, abstractC77828a, null);
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        this.value = str;
        this.date = localDate;
    }
}
