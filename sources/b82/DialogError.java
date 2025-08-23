package b82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogErrorProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b \u0010\u001f¨\u0006!"}, m122960d2 = {"Lb82/k;", "", "", "heading", "paragraph", "buttonLabel", "Lkotlin/Function0;", "", "onClick", "onDismiss", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "h", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.k, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DialogError {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String paragraph;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String buttonLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onClick;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onDismiss;

    public DialogError() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: c */
    public static final Unit m27387c() {
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m27388d() {
        return Unit.f159932a;
    }

    /* renamed from: e, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogError)) {
            return false;
        }
        DialogError dialogError = (DialogError) other;
        return Intrinsics.m123810e(this.heading, dialogError.heading) && Intrinsics.m123810e(this.paragraph, dialogError.paragraph) && Intrinsics.m123810e(this.buttonLabel, dialogError.buttonLabel) && Intrinsics.m123810e(this.onClick, dialogError.onClick) && Intrinsics.m123810e(this.onDismiss, dialogError.onDismiss);
    }

    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: g */
    public final Function0<Unit> m27391g() {
        return this.onClick;
    }

    @NotNull
    /* renamed from: h */
    public final Function0<Unit> m27392h() {
        return this.onDismiss;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.paragraph;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonLabel;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.onClick.hashCode()) * 31) + this.onDismiss.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final String getParagraph() {
        return this.paragraph;
    }

    @NotNull
    public String toString() {
        return "DialogError(heading=" + this.heading + ", paragraph=" + this.paragraph + ", buttonLabel=" + this.buttonLabel + ", onClick=" + this.onClick + ", onDismiss=" + this.onDismiss + ")";
    }

    public DialogError(String str, String str2, String str3, @NotNull Function0<Unit> onClick, @NotNull Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.heading = str;
        this.paragraph = str2;
        this.buttonLabel = str3;
        this.onClick = onClick;
        this.onDismiss = onDismiss;
    }

    public /* synthetic */ DialogError(String str, String str2, String str3, Function0 function0, Function0 function02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? new Function0() { // from class: b82.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DialogError.m27387c();
            }
        } : function0, (i14 & 16) != 0 ? new Function0() { // from class: b82.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DialogError.m27388d();
            }
        } : function02);
    }
}
