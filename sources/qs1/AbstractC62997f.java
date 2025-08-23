package qs1;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationTopBarModel.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\r\tB#\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lqs1/f;", "", "", "title", "subTitle", "Lqs1/e0;", "backNavigationIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lqs1/e0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "b", "Lqs1/e0;", "()Lqs1/e0;", "Lqs1/f$a;", "Lqs1/f$b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.f */
/* loaded from: classes18.dex */
public abstract class AbstractC62997f {

    /* renamed from: d */
    public static final int f251333d = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String subTitle;

    /* renamed from: c, reason: from kotlin metadata */
    public final TopBarNavigationIconModel backNavigationIcon;

    /* compiled from: ConversationTopBarModel.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lqs1/f$a;", "Lqs1/f;", "", "groupName", "participants", "Lqs1/e0;", "backNavigationIcon", "", "Lqs1/s;", "actions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lqs1/e0;Ljava/util/List;)V", "e", "Ljava/util/List;", "d", "()Ljava/util/List;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qs1.f$a */
    public static final class a extends AbstractC62997f {

        /* renamed from: f */
        public static final int f251337f = 8;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final List<GroupChatActionIconModel> actions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String groupName, @NotNull String participants, TopBarNavigationIconModel topBarNavigationIconModel, @NotNull List<GroupChatActionIconModel> actions) {
            super(groupName, participants, topBarNavigationIconModel, null);
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            Intrinsics.checkNotNullParameter(participants, "participants");
            Intrinsics.checkNotNullParameter(actions, "actions");
            this.actions = actions;
        }

        @NotNull
        /* renamed from: d */
        public final List<GroupChatActionIconModel> m196076d() {
            return this.actions;
        }
    }

    /* compiled from: ConversationTopBarModel.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lqs1/f$b;", "Lqs1/f;", "", "propertyName", "bookingDate", "Lqs1/e0;", "backNavigationIcon", "Lqs1/b0;", "badge", "Lqs1/d0;", "viewDetailsButton", "viewDetailsDeeplink", "", "isFullTakeOver", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lqs1/e0;Lqs1/b0;Lqs1/d0;Ljava/lang/String;Z)V", "e", "Lqs1/b0;", "d", "()Lqs1/b0;", PhoneLaunchActivity.TAG, "Lqs1/d0;", "()Lqs1/d0;", "g", "Ljava/lang/String;", "()Ljava/lang/String;", "h", "Z", "()Z", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qs1.f$b */
    public static final class b extends AbstractC62997f {

        /* renamed from: i */
        public static final int f251339i = 0;

        /* renamed from: e, reason: from kotlin metadata */
        public final SupplierBadgeModel badge;

        /* renamed from: f, reason: from kotlin metadata */
        public final SupplierViewDetailsModel viewDetailsButton;

        /* renamed from: g, reason: from kotlin metadata */
        public final String viewDetailsDeeplink;

        /* renamed from: h, reason: from kotlin metadata */
        public final boolean isFullTakeOver;

        public /* synthetic */ b(String str, String str2, TopBarNavigationIconModel topBarNavigationIconModel, SupplierBadgeModel c62990b0, SupplierViewDetailsModel c62994d0, String str3, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, topBarNavigationIconModel, c62990b0, c62994d0, (i14 & 32) != 0 ? null : str3, (i14 & 64) != 0 ? false : z14);
        }

        /* renamed from: d, reason: from getter */
        public final SupplierBadgeModel getBadge() {
            return this.badge;
        }

        /* renamed from: e, reason: from getter */
        public final SupplierViewDetailsModel getViewDetailsButton() {
            return this.viewDetailsButton;
        }

        /* renamed from: f, reason: from getter */
        public final String getViewDetailsDeeplink() {
            return this.viewDetailsDeeplink;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getIsFullTakeOver() {
            return this.isFullTakeOver;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String propertyName, @NotNull String bookingDate, TopBarNavigationIconModel topBarNavigationIconModel, SupplierBadgeModel c62990b0, SupplierViewDetailsModel c62994d0, String str, boolean z14) {
            super(propertyName, bookingDate, topBarNavigationIconModel, null);
            Intrinsics.checkNotNullParameter(propertyName, "propertyName");
            Intrinsics.checkNotNullParameter(bookingDate, "bookingDate");
            this.badge = c62990b0;
            this.viewDetailsButton = c62994d0;
            this.viewDetailsDeeplink = str;
            this.isFullTakeOver = z14;
        }
    }

    public /* synthetic */ AbstractC62997f(String str, String str2, TopBarNavigationIconModel topBarNavigationIconModel, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, topBarNavigationIconModel);
    }

    /* renamed from: a, reason: from getter */
    public final TopBarNavigationIconModel getBackNavigationIcon() {
        return this.backNavigationIcon;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public AbstractC62997f(String str, String str2, TopBarNavigationIconModel topBarNavigationIconModel) {
        this.title = str;
        this.subTitle = str2;
        this.backNavigationIcon = topBarNavigationIconModel;
    }
}
