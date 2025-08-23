package ur1;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorType.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\t\rB!\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lur1/q;", "", "", IconElement.JSON_PROPERTY_ICON, "Lkotlin/Function0;", "", "tryAgainAction", "<init>", "(ILkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIcon", "()I", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Lur1/q$a;", "Lur1/q$b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ur1.q */
/* loaded from: classes18.dex */
public abstract class AbstractC76270q {

    /* renamed from: a, reason: from kotlin metadata */
    public final int icon;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> tryAgainAction;

    public /* synthetic */ AbstractC76270q(int i14, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, function0);
    }

    @NotNull
    /* renamed from: a */
    public final Function0<Unit> m238949a() {
        return this.tryAgainAction;
    }

    /* compiled from: ErrorType.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lur1/q$b;", "Lur1/q;", "", "errorMessage", "", IconElement.JSON_PROPERTY_ICON, "Lkotlin/Function0;", "", "tryAgainAction", "<init>", "(Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ur1.q$b */
    public static final class b extends AbstractC76270q {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String errorMessage;

        public /* synthetic */ b(String str, int i14, Function0 function0, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i15 & 2) != 0 ? C18515R.drawable.icon__info : i14, function0);
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String errorMessage, int i14, @NotNull Function0<Unit> tryAgainAction) {
            super(i14, tryAgainAction, null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(tryAgainAction, "tryAgainAction");
            this.errorMessage = errorMessage;
        }
    }

    public AbstractC76270q(int i14, Function0<Unit> function0) {
        this.icon = i14;
        this.tryAgainAction = function0;
    }

    /* compiled from: ErrorType.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lur1/q$a;", "Lur1/q;", "", GrowthMobileProviderImpl.MESSAGE, IconElement.JSON_PROPERTY_ICON, "Lkotlin/Function0;", "", "tryAgainAction", "<init>", "(IILkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "b", "()I", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ur1.q$a */
    public static final class a extends AbstractC76270q {

        /* renamed from: c, reason: from kotlin metadata */
        public final int message;

        public /* synthetic */ a(int i14, int i15, Function0 function0, int i16, DefaultConstructorMarker defaultConstructorMarker) {
            this((i16 & 1) != 0 ? C9130R.string.loom_error_view_message : i14, (i16 & 2) != 0 ? C18515R.drawable.icon__info : i15, function0);
        }

        /* renamed from: b, reason: from getter */
        public final int getMessage() {
            return this.message;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, int i15, @NotNull Function0<Unit> tryAgainAction) {
            super(i15, tryAgainAction, null);
            Intrinsics.checkNotNullParameter(tryAgainAction, "tryAgainAction");
            this.message = i14;
        }
    }
}
