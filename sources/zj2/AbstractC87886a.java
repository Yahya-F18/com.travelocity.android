package zj2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iz2.InterfaceC35840b;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.PackageClientsideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyEvent;
import kotlin.PackageSearchCardAction;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSearchListInteraction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lzj2/a;", "", "<init>", "()V", "e", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PhoneLaunchActivity.TAG, "Lzj2/a$a;", "Lzj2/a$b;", "Lzj2/a$c;", "Lzj2/a$d;", "Lzj2/a$e;", "Lzj2/a$f;", "Lzj2/a$g;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj2.a */
/* loaded from: classes2.dex */
public abstract class AbstractC87886a {

    /* compiled from: PackageSearchListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lzj2/a$a;", "Lzj2/a;", "Ltp1/x0;", "oneKeyLoyaltyEvent", "<init>", "(Ltp1/x0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltp1/x0;", "()Ltp1/x0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj2.a$a */
    public static final class a extends AbstractC87886a {

        /* renamed from: b */
        public static final int f363787b = OneKeyLoyaltyEvent.f298532c;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final OneKeyLoyaltyEvent oneKeyLoyaltyEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull OneKeyLoyaltyEvent oneKeyLoyaltyEvent) {
            super(null);
            Intrinsics.checkNotNullParameter(oneKeyLoyaltyEvent, "oneKeyLoyaltyEvent");
            this.oneKeyLoyaltyEvent = oneKeyLoyaltyEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyLoyaltyEvent getOneKeyLoyaltyEvent() {
            return this.oneKeyLoyaltyEvent;
        }
    }

    /* compiled from: PackageSearchListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007R)\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lzj2/a$b;", "Lzj2/a;", "", "Lkotlin/Pair;", "", "adaptExEvents", "<init>", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj2.a$b */
    public static final class b extends AbstractC87886a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<String, String>> adaptExEvents;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull List<Pair<String, String>> adaptExEvents) {
            super(null);
            Intrinsics.checkNotNullParameter(adaptExEvents, "adaptExEvents");
            this.adaptExEvents = adaptExEvents;
        }

        @NotNull
        /* renamed from: a */
        public final List<Pair<String, String>> m276440a() {
            return this.adaptExEvents;
        }
    }

    /* compiled from: PackageSearchListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lzj2/a$c;", "Lzj2/a;", "Ldh1/l;", "data", "<init>", "(Ldh1/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldh1/l;", "()Ldh1/l;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj2.a$c */
    public static final class c extends AbstractC87886a {

        /* renamed from: b */
        public static final int f363790b = PackageSearchCardAction.f75529h;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PackageSearchCardAction data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull PackageSearchCardAction data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageSearchCardAction getData() {
            return this.data;
        }
    }

    /* compiled from: PackageSearchListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lzj2/a$d;", "Lzj2/a;", "Lke/l;", "analytics", "<init>", "(Lke/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "()Lke/l;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj2.a$d */
    public static final class d extends AbstractC87886a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull ClientSideAnalytics analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: PackageSearchListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lzj2/a$e;", "Lzj2/a;", "Lke/q2;", "analytics", "<init>", "(Lke/q2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/q2;", "()Lke/q2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj2.a$e */
    public static final class e extends AbstractC87886a {

        /* renamed from: a, reason: from kotlin metadata */
        public final PackageClientsideAnalytics analytics;

        public e(PackageClientsideAnalytics packageClientsideAnalytics) {
            super(null);
            this.analytics = packageClientsideAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final PackageClientsideAnalytics getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: PackageSearchListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lzj2/a$f;", "Lzj2/a;", "Liz2/b;", "action", "<init>", "(Liz2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liz2/b;", "getAction", "()Liz2/b;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj2.a$f */
    public static final class f extends AbstractC87886a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC35840b action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull InterfaceC35840b action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }
    }

    /* compiled from: PackageSearchListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lzj2/a$g;", "Lzj2/a;", "Lke/s3;", "uiLinkAction", "<init>", "(Lke/s3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/s3;", "()Lke/s3;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj2.a$g */
    public static final class g extends AbstractC87886a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final UiLinkAction uiLinkAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull UiLinkAction uiLinkAction) {
            super(null);
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            this.uiLinkAction = uiLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
        }
    }

    public /* synthetic */ AbstractC87886a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC87886a() {
    }
}
