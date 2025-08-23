package c02;

import bb2.InterfaceC6298b;
import bb2.InterfaceC6299c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import jo.DemandSurgeTripTrendsCardFragment;
import jo.DiscoveryCard;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoverySlimCard;
import jo.DiscoveryStandardLink;
import jo.DiscoveryUILinkActionFragment;
import kb2.TripsViewData;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p295ho.CollectionClickstreamAnalytics;

/* compiled from: DiscoveryInteraction.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0015\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0015\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-¨\u0006."}, m122960d2 = {"Lc02/s;", "", "<init>", "()V", "j", "l", "k", "m", "o", "p", "t", "u", "n", "i", "s", "e", "g", PhoneLaunchActivity.TAG, "d", "h", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "r", "q", "Lc02/s$a;", "Lc02/s$b;", "Lc02/s$c;", "Lc02/s$d;", "Lc02/s$e;", "Lc02/s$f;", "Lc02/s$g;", "Lc02/s$h;", "Lc02/s$i;", "Lc02/s$j;", "Lc02/s$k;", "Lc02/s$l;", "Lc02/s$m;", "Lc02/s$n;", "Lc02/s$o;", "Lc02/s$p;", "Lc02/s$q;", "Lc02/s$r;", "Lc02/s$s;", "Lc02/s$t;", "Lc02/s$u;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.s */
/* loaded from: classes19.dex */
public abstract class AbstractC7318s {

    /* renamed from: a */
    public static final int f37963a = 0;

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$a;", "Lc02/s;", "Ljo/b9;", "data", "<init>", "(Ljo/b9;)V", "b", "Ljo/b9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/b9;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$a */
    public static final class a extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryUILinkActionFragment data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull DiscoveryUILinkActionFragment data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryUILinkActionFragment getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$b;", "Lc02/s;", "", "payload", "<init>", "(Ljava/lang/String;)V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$b */
    public static final class b extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        public final String payload;

        public b(String str) {
            super(null);
            this.payload = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lc02/s$c;", "Lc02/s;", "Lke/l;", "data", "", "payload", "<init>", "(Lke/l;Ljava/lang/String;)V", "b", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$c */
    public static final class c extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ClientSideAnalytics data;

        /* renamed from: c, reason: from kotlin metadata */
        public final String payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull ClientSideAnalytics data, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.payload = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getData() {
            return this.data;
        }

        /* renamed from: b, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$d;", "Lc02/s;", "Ljo/c3;", "data", "<init>", "(Ljo/c3;)V", "b", "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$d */
    public static final class d extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryClientSideAnalytics data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull DiscoveryClientSideAnalytics data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$e;", "Lc02/s;", "Ljo/c3;", "data", "<init>", "(Ljo/c3;)V", "b", "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$e */
    public static final class e extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryClientSideAnalytics data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull DiscoveryClientSideAnalytics data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$f;", "Lc02/s;", "Ljo/c3;", "data", "<init>", "(Ljo/c3;)V", "b", "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$f */
    public static final class f extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryClientSideAnalytics data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull DiscoveryClientSideAnalytics data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$g;", "Lc02/s;", "Ljo/c3;", "data", "<init>", "(Ljo/c3;)V", "b", "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$g */
    public static final class g extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryClientSideAnalytics data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull DiscoveryClientSideAnalytics data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$h;", "Lc02/s;", "Ljo/g1$a;", "data", "<init>", "(Ljo/g1$a;)V", "b", "Ljo/g1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/g1$a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$h */
    public static final class h extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DemandSurgeTripTrendsCardFragment.Action data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull DemandSurgeTripTrendsCardFragment.Action data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DemandSurgeTripTrendsCardFragment.Action getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\n\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lc02/s$i;", "Lc02/s;", "", "url", "Lke/l;", "clientSideAnalytics", "Lho/a;", "collectionClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lke/l;Lho/a;)V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/l;", "d", "Lho/a;", "()Lho/a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$i */
    public static final class i extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String url;

        /* renamed from: c, reason: from kotlin metadata */
        public final ClientSideAnalytics clientSideAnalytics;

        /* renamed from: d, reason: from kotlin metadata */
        public final CollectionClickstreamAnalytics collectionClickstreamAnalytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(@NotNull String url, ClientSideAnalytics clientSideAnalytics, CollectionClickstreamAnalytics collectionClickstreamAnalytics) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.clientSideAnalytics = clientSideAnalytics;
            this.collectionClickstreamAnalytics = collectionClickstreamAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final CollectionClickstreamAnalytics getCollectionClickstreamAnalytics() {
            return this.collectionClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lc02/s$j;", "Lc02/s;", "Ljo/b2$b;", "data", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljo/b2$b;I)V", "b", "Ljo/b2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/b2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "()I", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$j */
    public static final class j extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryCard.CardAction data;

        /* renamed from: c, reason: from kotlin metadata */
        public final int index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(@NotNull DiscoveryCard.CardAction data, int i14) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.index = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryCard.CardAction getData() {
            return this.data;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public /* synthetic */ j(DiscoveryCard.CardAction bVar, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, (i15 & 2) != 0 ? 0 : i14);
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lc02/s$k;", "Lc02/s;", "Ljo/c3;", "data", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljo/c3;I)V", "b", "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getIndex", "()I", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$k */
    public static final class k extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryClientSideAnalytics data;

        /* renamed from: c, reason: from kotlin metadata */
        public final int index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(@NotNull DiscoveryClientSideAnalytics data, int i14) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.index = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lc02/s$l;", "Lc02/s;", "Ljo/c3;", "data", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljo/c3;I)V", "b", "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "()I", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$l */
    public static final class l extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryClientSideAnalytics data;

        /* renamed from: c, reason: from kotlin metadata */
        public final int index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(@NotNull DiscoveryClientSideAnalytics data, int i14) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.index = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public /* synthetic */ l(DiscoveryClientSideAnalytics discoveryClientSideAnalytics, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(discoveryClientSideAnalytics, (i15 & 2) != 0 ? 0 : i14);
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$m;", "Lc02/s;", "Ljo/o8$a;", "data", "<init>", "(Ljo/o8$a;)V", "b", "Ljo/o8$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/o8$a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$m */
    public static final class m extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryStandardLink.Action data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(@NotNull DiscoveryStandardLink.Action data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryStandardLink.Action getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$n;", "Lc02/s;", "Ljo/e8$a;", "data", "<init>", "(Ljo/e8$a;)V", "b", "Ljo/e8$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/e8$a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$n */
    public static final class n extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final DiscoverySlimCard.Action data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(@NotNull DiscoverySlimCard.Action data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoverySlimCard.Action getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$o;", "Lc02/s;", "Lke/l;", "data", "<init>", "(Lke/l;)V", "b", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/l;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$o */
    public static final class o extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ClientSideAnalytics data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(@NotNull ClientSideAnalytics data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$p;", "Lc02/s;", "Ljo/c3;", "data", "<init>", "(Ljo/c3;)V", "b", "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$p */
    public static final class p extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        public final DiscoveryClientSideAnalytics data;

        public p(DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
            super(null);
            this.data = discoveryClientSideAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lc02/s$q;", "Lc02/s;", "Lke/l;", "data", "Lc02/s$q$a;", "cardType", "<init>", "(Lke/l;Lc02/s$q$a;)V", "b", "Lke/l;", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc02/s$q$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc02/s$q$a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$q */
    public static final class q extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ClientSideAnalytics data;

        /* renamed from: c, reason: from kotlin metadata */
        public final a cardType;

        /* compiled from: DiscoveryInteraction.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lc02/s$q$a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc02/s$q$a$a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: c02.s$q$a */
        public static abstract class a {

            /* compiled from: DiscoveryInteraction.kt */
            @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lc02/s$q$a$a;", "Lc02/s$q$a;", "", "payload", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: c02.s$q$a$a, reason: collision with other inner class name and from toString */
            public static final /* data */ class BundleAndSave extends a {

                /* renamed from: a, reason: from kotlin metadata and from toString */
                public final String payload;

                public BundleAndSave(String str) {
                    super(null);
                    this.payload = str;
                }

                /* renamed from: a, reason: from getter */
                public final String getPayload() {
                    return this.payload;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof BundleAndSave) && Intrinsics.m123810e(this.payload, ((BundleAndSave) other).payload);
                }

                public int hashCode() {
                    String str = this.payload;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                @NotNull
                public String toString() {
                    return "BundleAndSave(payload=" + this.payload + ")";
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(@NotNull ClientSideAnalytics data, a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.cardType = aVar;
        }

        /* renamed from: a, reason: from getter */
        public final a getCardType() {
            return this.cardType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$r;", "Lc02/s;", "Lke/l;", "data", "<init>", "(Lke/l;)V", "b", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/l;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$r */
    public static final class r extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ClientSideAnalytics data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(@NotNull ClientSideAnalytics data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$s;", "Lc02/s;", "Lke/s3;", "data", "<init>", "(Lke/s3;)V", "b", "Lke/s3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/s3;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$s */
    public static final class s extends AbstractC7318s {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final UiLinkAction data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(@NotNull UiLinkAction data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction getData() {
            return this.data;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\t¨\u0006\n"}, m122960d2 = {"Lc02/s$t;", "Lc02/s;", "Lbb2/b;", "", "isLoading", "<init>", "(Z)V", "b", "Z", "()Z", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$t */
    public static final class t extends AbstractC7318s implements InterfaceC6298b {

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isLoading;

        public t(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        @Override // bb2.InterfaceC6298b
        /* renamed from: isLoading, reason: from getter */
        public boolean getIsLoading() {
            return this.isLoading;
        }
    }

    /* compiled from: DiscoveryInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lc02/s$u;", "Lc02/s;", "Lbb2/c;", "Lkb2/k2;", "tripsViewData", "<init>", "(Lkb2/k2;)V", "b", "Lkb2/k2;", "getTripsViewData", "()Lkb2/k2;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.s$u */
    public static final class u extends AbstractC7318s implements InterfaceC6299c {

        /* renamed from: c */
        public static final int f37992c = TripsViewData.f151558e;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final TripsViewData tripsViewData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(@NotNull TripsViewData tripsViewData) {
            super(null);
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            this.tripsViewData = tripsViewData;
        }

        @Override // bb2.InterfaceC6299c
        @NotNull
        public TripsViewData getTripsViewData() {
            return this.tripsViewData;
        }
    }

    public /* synthetic */ AbstractC7318s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC7318s() {
    }
}
