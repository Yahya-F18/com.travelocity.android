package xi2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import vi2.AbstractC77828a;

/* compiled from: FieldModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B3\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0018\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0013\u0010!\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b \u0010\fR\u0013\u0010\"\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000e\u0082\u0001\u0005#$%&'¨\u0006("}, m122960d2 = {"Lxi2/e;", "", "", "isFocused", "isRequired", "", "requiredErrorMessage", "Lvi2/a;", "validationResult", "<init>", "(ZZLjava/lang/String;Lvi2/a;)V", "b", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "Z", PhoneLaunchActivity.TAG, "()Z", "setFocused", "(Z)V", "g", "setRequired", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "setRequiredErrorMessage", "(Ljava/lang/String;)V", "d", "Lvi2/a;", "e", "()Lvi2/a;", "setValidationResult", "(Lvi2/a;)V", "h", "isValid", "validationMessage", "Lxi2/a;", "Lxi2/b;", "Lxi2/c;", "Lxi2/f;", "Lxi2/k;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi2.e */
/* loaded from: classes2.dex */
public abstract class AbstractC83026e {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isFocused;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isRequired;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String requiredErrorMessage;

    /* renamed from: d, reason: from kotlin metadata */
    public AbstractC77828a validationResult;

    public /* synthetic */ AbstractC83026e(boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, z15, str, abstractC77828a);
    }

    /* renamed from: a */
    public final String m262131a() {
        AbstractC77828a abstractC77828a = this.validationResult;
        if (abstractC77828a == null || !(abstractC77828a instanceof AbstractC77828a.a)) {
            return null;
        }
        return ((AbstractC77828a.a) abstractC77828a).getErrorMessage();
    }

    /* renamed from: b */
    public final Boolean m262132b() {
        AbstractC77828a abstractC77828a = this.validationResult;
        if (abstractC77828a != null) {
            return Boolean.valueOf(abstractC77828a instanceof AbstractC77828a.b);
        }
        return null;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getRequiredErrorMessage() {
        return this.requiredErrorMessage;
    }

    /* renamed from: d */
    public final String m262134d() {
        return m262131a();
    }

    /* renamed from: e, reason: from getter */
    public final AbstractC77828a getValidationResult() {
        return this.validationResult;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    /* renamed from: h */
    public final Boolean m262138h() {
        return m262132b();
    }

    public AbstractC83026e(boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a) {
        this.isFocused = z14;
        this.isRequired = z15;
        this.requiredErrorMessage = str;
        this.validationResult = abstractC77828a;
    }
}
