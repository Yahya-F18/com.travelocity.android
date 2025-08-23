package zh2;

import af2.DetailsDialogAction;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import iz2.InterfaceC35840b;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;

/* compiled from: LodgingProductCardInteraction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m122960d2 = {"Lzh2/i;", "", "<init>", "()V", "d", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "h", "g", "b", "Lzh2/i$a;", "Lzh2/i$b;", "Lzh2/i$c;", "Lzh2/i$d;", "Lzh2/i$e;", "Lzh2/i$f;", "Lzh2/i$g;", "Lzh2/i$h;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zh2.i */
/* loaded from: classes19.dex */
public abstract class AbstractC87370i {

    /* compiled from: LodgingProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lzh2/i$a;", "Lzh2/i;", "Lke/l;", "closeAnalytics", "", "closeAccessibility", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lke/l;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "b", "()Lke/l;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.i$a, reason: from toString */
    public static final /* data */ class ChangeRoomInteraction extends AbstractC87370i {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics closeAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String closeAccessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeRoomInteraction(@NotNull ClientSideAnalytics closeAnalytics, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
            this.closeAnalytics = closeAnalytics;
            this.closeAccessibility = str;
            this.label = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getCloseAccessibility() {
            return this.closeAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ClientSideAnalytics getCloseAnalytics() {
            return this.closeAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangeRoomInteraction)) {
                return false;
            }
            ChangeRoomInteraction changeRoomInteraction = (ChangeRoomInteraction) other;
            return Intrinsics.m123810e(this.closeAnalytics, changeRoomInteraction.closeAnalytics) && Intrinsics.m123810e(this.closeAccessibility, changeRoomInteraction.closeAccessibility) && Intrinsics.m123810e(this.label, changeRoomInteraction.label);
        }

        public int hashCode() {
            int iHashCode = this.closeAnalytics.hashCode() * 31;
            String str = this.closeAccessibility;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.label;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ChangeRoomInteraction(closeAnalytics=" + this.closeAnalytics + ", closeAccessibility=" + this.closeAccessibility + ", label=" + this.label + ")";
        }
    }

    /* compiled from: LodgingProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzh2/i$b;", "Lzh2/i;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.i$b */
    public static final class b extends AbstractC87370i {

        /* renamed from: a */
        @NotNull
        public static final b f361719a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: LodgingProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lzh2/i$c;", "Lzh2/i;", "Lke/l;", "closeAnalytics", "", "closeAccessibility", "<init>", "(Lke/l;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "b", "()Lke/l;", "Ljava/lang/String;", "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.i$c */
    public static final class c extends AbstractC87370i {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ClientSideAnalytics closeAnalytics;

        /* renamed from: b, reason: from kotlin metadata */
        public final String closeAccessibility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull ClientSideAnalytics closeAnalytics, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
            this.closeAnalytics = closeAnalytics;
            this.closeAccessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getCloseAccessibility() {
            return this.closeAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ClientSideAnalytics getCloseAnalytics() {
            return this.closeAnalytics;
        }
    }

    /* compiled from: LodgingProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzh2/i$d;", "Lzh2/i;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.i$d */
    public static final class d extends AbstractC87370i {

        /* renamed from: a */
        @NotNull
        public static final d f361722a = new d();

        public d() {
            super(null);
        }
    }

    /* compiled from: LodgingProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lzh2/i$e;", "Lzh2/i;", "Laf2/d;", "dialogAction", "<init>", "(Laf2/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Laf2/d;", "()Laf2/d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.i$e */
    public static final class e extends AbstractC87370i {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final DetailsDialogAction dialogAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull DetailsDialogAction dialogAction) {
            super(null);
            Intrinsics.checkNotNullParameter(dialogAction, "dialogAction");
            this.dialogAction = dialogAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DetailsDialogAction getDialogAction() {
            return this.dialogAction;
        }
    }

    /* compiled from: LodgingProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lzh2/i$f;", "Lzh2/i;", "Loy/c1$j0;", "linkAction", "<init>", "(Loy/c1$j0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/c1$j0;", "()Loy/c1$j0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.i$f */
    public static final class f extends AbstractC87370i {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LodgingCard.OnShoppingNavigateToURI linkAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull LodgingCard.OnShoppingNavigateToURI linkAction) {
            super(null);
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.linkAction = linkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCard.OnShoppingNavigateToURI getLinkAction() {
            return this.linkAction;
        }
    }

    /* compiled from: LodgingProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lzh2/i$g;", "Lzh2/i;", "", "actionId", "actionName", Element.JSON_PROPERTY_KEY, "payLoad", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.i$g, reason: from toString */
    public static final /* data */ class SummaryFooterViewButtonAction extends AbstractC87370i {

        /* renamed from: e */
        public static final int f361725e = 0;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payLoad;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryFooterViewButtonAction(@NotNull String actionId, @NotNull String actionName, @NotNull String key, @NotNull String payLoad) {
            super(null);
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(actionName, "actionName");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(payLoad, "payLoad");
            this.actionId = actionId;
            this.actionName = actionName;
            this.key = key;
            this.payLoad = payLoad;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getActionName() {
            return this.actionName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getPayLoad() {
            return this.payLoad;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SummaryFooterViewButtonAction)) {
                return false;
            }
            SummaryFooterViewButtonAction summaryFooterViewButtonAction = (SummaryFooterViewButtonAction) other;
            return Intrinsics.m123810e(this.actionId, summaryFooterViewButtonAction.actionId) && Intrinsics.m123810e(this.actionName, summaryFooterViewButtonAction.actionName) && Intrinsics.m123810e(this.key, summaryFooterViewButtonAction.key) && Intrinsics.m123810e(this.payLoad, summaryFooterViewButtonAction.payLoad);
        }

        public int hashCode() {
            return (((((this.actionId.hashCode() * 31) + this.actionName.hashCode()) * 31) + this.key.hashCode()) * 31) + this.payLoad.hashCode();
        }

        @NotNull
        public String toString() {
            return "SummaryFooterViewButtonAction(actionId=" + this.actionId + ", actionName=" + this.actionName + ", key=" + this.key + ", payLoad=" + this.payLoad + ")";
        }
    }

    /* compiled from: LodgingProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lzh2/i$h;", "Lzh2/i;", "Liz2/b;", "linkAction", "<init>", "(Liz2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liz2/b;", "getLinkAction", "()Liz2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.i$h */
    public static final class h extends AbstractC87370i {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC35840b linkAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull InterfaceC35840b linkAction) {
            super(null);
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.linkAction = linkAction;
        }
    }

    public /* synthetic */ AbstractC87370i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC87370i() {
    }
}
