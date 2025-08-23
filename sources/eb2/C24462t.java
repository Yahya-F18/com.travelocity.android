package eb2;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import db2.AbstractC21564u;
import db2.C21552i0;
import eb2.AbstractC24458p;
import fb2.InterfaceC26722a;
import fb2.TripsValidatedInputChangeAnalytics;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kb2.C39057d2;
import kb2.C39075i0;
import kb2.C39102p1;
import kb2.C39124x;
import kb2.EnumC39121w;
import kb2.SaveItemToTripInput;
import kb2.TripItem;
import kb2.TripsInputItem;
import kb2.TripsSubscriptionAttributesData;
import kb2.TripsViewData;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lb2.C43386a;
import lb2.C43389d;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md0.TripCreationMetadataInput;
import md0.TripItemInput;
import md0.TripsPlanInput;
import md0.TripsSaveItemAttributesInput;
import md0.TripsSubscriptionAttributesInput;
import md0.yu3;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import wt2.C80866a;
import xa2.C81909c;
import za2.AbstractC86996p;
import za2.AbstractC86999s;
import za2.ClientSideAnalytics;

/* compiled from: TripsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0015BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020\u00142\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u0013\u00100\u001a\u00020/*\u00020,H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00106\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J#\u0010;\u001a\b\u0012\u0004\u0012\u00020:082\f\u00109\u001a\b\u0012\u0004\u0012\u00020208H\u0002¢\u0006\u0004\b;\u0010<R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b;\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010O¨\u0006P"}, m122960d2 = {"Leb2/t;", "Leb2/s;", "Lmd0/u40;", "contextInput", "Landroid/content/Context;", "context", "Ldb2/i0;", "tripsService", "Ltz2/v;", "tracking", "Llb2/d;", "viewProvider", "Llb2/a;", "formProvider", "Lwt2/a;", "intentLauncher", "<init>", "(Lmd0/u40;Landroid/content/Context;Ldb2/i0;Ltz2/v;Llb2/d;Llb2/a;Lwt2/a;)V", "Leb2/p;", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Leb2/p;)V", "Leb2/a;", "b", "(Leb2/a;)V", "Leb2/e;", "e", "(Leb2/e;)V", "Leb2/l;", PhoneLaunchActivity.TAG, "(Leb2/l;)V", "Leb2/b;", "g", "(Leb2/b;)V", "", "Lfb2/a;", "inputAnalyticsList", "h", "(Ljava/util/List;)V", "Lfb2/c;", "inputAnalytics", "i", "(Lfb2/c;)V", "Leb2/p$c;", "d", "(Leb2/p$c;)V", "Leb2/t$a;", "k", "(Leb2/p$c;)Leb2/t$a;", "", "url", "Leb2/j0;", "target", "j", "(Ljava/lang/String;Leb2/j0;)V", "", "inputs", "Lmd0/df1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Set;)Ljava/util/Set;", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ldb2/i0;", "getTripsService", "()Ldb2/i0;", "Ltz2/v;", "getTracking", "()Ltz2/v;", "Llb2/d;", "getViewProvider", "()Llb2/d;", "Llb2/a;", "getFormProvider", "()Llb2/a;", "Lwt2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eb2.t */
/* loaded from: classes19.dex */
public final class C24462t implements InterfaceC24461s {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C21552i0 tripsService;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C43389d viewProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C43386a formProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C80866a intentLauncher;

    /* compiled from: TripsActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Leb2/t$a;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leb2/t$a$a;", "Leb2/t$a$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.t$a */
    public static abstract class a {

        /* compiled from: TripsActionHandler.kt */
        @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leb2/t$a$a;", "Leb2/t$a;", "", BottomSheetElement.JSON_PROPERTY_IS_MODAL, "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: eb2.t$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class Launch extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean isModal;

            public Launch(boolean z14) {
                super(null);
                this.isModal = z14;
            }

            /* renamed from: a, reason: from getter */
            public final boolean getIsModal() {
                return this.isModal;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Launch) && this.isModal == ((Launch) other).isModal;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isModal);
            }

            @NotNull
            public String toString() {
                return "Launch(isModal=" + this.isModal + ")";
            }
        }

        /* compiled from: TripsActionHandler.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Leb2/t$a$b;", "Leb2/t$a;", "<init>", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: eb2.t$a$b */
        public static final class b extends a {

            /* renamed from: a */
            @NotNull
            public static final b f87084a = new b();

            public b() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: TripsActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.t$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f87085a;

        static {
            int[] iArr = new int[EnumC24456n0.values().length];
            try {
                iArr[EnumC24456n0.f87013A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC24456n0.f87014B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC24456n0.f87033s.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f87085a = iArr;
        }
    }

    public C24462t(@NotNull ContextInput contextInput, @NotNull Context context, @NotNull C21552i0 tripsService, @NotNull InterfaceC74590v tracking, @NotNull C43389d viewProvider, @NotNull C43386a formProvider, @NotNull C80866a intentLauncher) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripsService, "tripsService");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        Intrinsics.checkNotNullParameter(formProvider, "formProvider");
        Intrinsics.checkNotNullParameter(intentLauncher, "intentLauncher");
        this.contextInput = contextInput;
        this.context = context;
        this.tripsService = tripsService;
        this.tracking = tracking;
        this.viewProvider = viewProvider;
        this.formProvider = formProvider;
        this.intentLauncher = intentLauncher;
    }

    @Override // eb2.InterfaceC24461s
    /* renamed from: a */
    public void mo72259a(@NotNull AbstractC24458p action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ClientSideAnalytics analytics = action.getAnalytics();
        InterfaceC74590v.a.m234672f(this.tracking, analytics.getReferrerID(), analytics.getLinkName(), null, null, 12, null);
        if (action instanceof SaveItemToTripAction) {
            m72264f((SaveItemToTripAction) action);
            return;
        }
        if (action instanceof OpenCreateNewTripDrawerForItemAction) {
            m72263e((OpenCreateNewTripDrawerForItemAction) action);
            return;
        }
        if (action instanceof AbstractC24458p.DismissDrawerAction) {
            this.viewProvider.m136793e(AbstractC21564u.a.f74484a);
            return;
        }
        if (action instanceof CreateTripFromItemAction) {
            m72265g((CreateTripFromItemAction) action);
            return;
        }
        if (action instanceof CreateNewTripAction) {
            m72260b((CreateNewTripAction) action);
            return;
        }
        if (action instanceof AbstractC24458p.UnsaveItemFromTripAction) {
            AbstractC24458p.UnsaveItemFromTripAction unsaveItemFromTripAction = (AbstractC24458p.UnsaveItemFromTripAction) action;
            this.tripsService.m63294k(C24463u.m72278h(unsaveItemFromTripAction.getTripEntity()), C39075i0.m116692a(unsaveItemFromTripAction.getTripItem()));
            return;
        }
        if (action instanceof AbstractC24458p.NavigateToViewAction) {
            this.viewProvider.m136789a(new TripsViewData(null, null, null, null, 12, null));
            m72262d((AbstractC24458p.NavigateToViewAction) action);
            return;
        }
        if (action instanceof AbstractC24458p.LinkAction) {
            AbstractC24458p.LinkAction linkAction = (AbstractC24458p.LinkAction) action;
            AbstractC86996p uri = linkAction.getUri();
            if (uri instanceof AbstractC86996p.Http) {
                m72268j(((AbstractC86996p.Http) linkAction.getUri()).getValue(), linkAction.getTarget());
                return;
            }
            if (uri instanceof AbstractC86996p.Tel) {
                this.intentLauncher.m255861b(this.context, ((AbstractC86996p.Tel) linkAction.getUri()).getPhone());
            } else if (uri instanceof AbstractC86996p.Geo) {
                m72268j(((AbstractC86996p.Geo) linkAction.getUri()).getValue(), linkAction.getTarget());
            } else {
                if (!(uri instanceof AbstractC86996p.Email)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.intentLauncher.m255860a(this.context, ((AbstractC86996p.Email) linkAction.getUri()).getEmail());
            }
        }
    }

    /* renamed from: b */
    public final void m72260b(CreateNewTripAction action) {
        Set<GraphQLPairInput> setM72261c = m72261c(CollectionsKt.m123362v1(action.m72165c()));
        if (setM72261c.isEmpty()) {
            setM72261c = null;
        }
        if (setM72261c == null) {
            return;
        }
        this.tripsService.m63291f(CollectionsKt.m123352q1(setM72261c));
    }

    /* renamed from: c */
    public final Set<GraphQLPairInput> m72261c(Set<String> inputs) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = inputs.iterator();
        boolean z14 = false;
        while (it.hasNext()) {
            TripsInputItem<?> tripsInputItemM136785b = this.formProvider.m136785b((String) it.next());
            if (tripsInputItemM136785b != null) {
                String strM116633c = tripsInputItemM136785b.m116633c();
                List<AbstractC86999s> listM116634d = tripsInputItemM136785b.m116634d();
                if (listM116634d == null || listM116634d.isEmpty()) {
                    linkedHashSet.add(new GraphQLPairInput(tripsInputItemM136785b.getId(), strM116633c));
                } else {
                    String strMo259378a = C81909c.m259381c().mo259378a(strM116633c, tripsInputItemM136785b.m116634d());
                    if (StringsKt.m130339n0(strMo259378a)) {
                        linkedHashSet.add(new GraphQLPairInput(tripsInputItemM136785b.getId(), strM116633c));
                    } else {
                        InterfaceC53449i1<String> interfaceC53449i1M116631a = tripsInputItemM136785b.m116631a();
                        if (interfaceC53449i1M116631a != null) {
                            interfaceC53449i1M116631a.setValue(strMo259378a);
                        }
                        z14 = true;
                    }
                }
            }
        }
        return !z14 ? linkedHashSet : C41081x.m123629e();
    }

    /* renamed from: d */
    public final void m72262d(AbstractC24458p.NavigateToViewAction action) {
        String viewUrl = action.getViewUrl();
        if (viewUrl == null || viewUrl.length() == 0) {
            return;
        }
        a aVarM72269k = m72269k(action);
        if (aVarM72269k instanceof a.Launch) {
            C80866a.m255859d(this.intentLauncher, this.context, action.getViewUrl(), false, ((a.Launch) aVarM72269k).getIsModal(), false, false, 32, null);
        }
    }

    /* renamed from: e */
    public final void m72263e(OpenCreateNewTripDrawerForItemAction action) {
        Map<String, String> mapM116620b;
        Set<String> setKeySet;
        TripsPlan saveItemInput = action.getCreateTripMetadata().getSaveItemInput();
        TripsSubscriptionAttributesData subscriptionAttributes = action.getCreateTripMetadata().getSaveItemInput().getSubscriptionAttributes();
        TripsSubscriptionAttributesInput tripsSubscriptionAttributesInputM116626a = null;
        Set<GraphQLPairInput> setM72261c = (subscriptionAttributes == null || (mapM116620b = subscriptionAttributes.m116620b()) == null || (setKeySet = mapM116620b.keySet()) == null) ? null : m72261c(setKeySet);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0<TripsSaveItemAttributesInput> abstractC46506w0M116803a = C39102p1.m116803a(saveItemInput.getAttributes());
        String itemId = saveItemInput.getItemId();
        EnumC39121w pageLocation = saveItemInput.getPageLocation();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(pageLocation != null ? C39124x.m116887b(pageLocation) : null);
        TripsSubscriptionAttributesData subscriptionAttributes2 = action.getCreateTripMetadata().getSaveItemInput().getSubscriptionAttributes();
        if (subscriptionAttributes2 != null) {
            tripsSubscriptionAttributesInputM116626a = C39057d2.m116626a(subscriptionAttributes2, setM72261c != null ? CollectionsKt.m123352q1(setM72261c) : null);
        }
        this.viewProvider.m136793e(new AbstractC21564u.Creation(companion.m146519c(new TripCreationMetadataInput(null, null, null, companion.m146519c(new TripsPlanInput(abstractC46506w0M116803a, itemId, abstractC46506w0M146519c, null, null, companion.m146519c(tripsSubscriptionAttributesInputM116626a), null, 88, null)), 7, null))));
    }

    /* renamed from: f */
    public final void m72264f(SaveItemToTripAction action) {
        TripsSubscriptionAttributesInput tripsSubscriptionAttributesInputM116626a;
        Map<String, String> mapM116620b;
        Set<String> setKeySet;
        TripsPlan tripsPlan = action.getTripsPlan();
        if (tripsPlan == null) {
            return;
        }
        TripsSubscriptionAttributesData subscriptionAttributes = tripsPlan.getSubscriptionAttributes();
        Set<GraphQLPairInput> setM72261c = (subscriptionAttributes == null || (mapM116620b = subscriptionAttributes.m116620b()) == null || (setKeySet = mapM116620b.keySet()) == null) ? null : m72261c(setKeySet);
        C21552i0 c21552i0 = this.tripsService;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.a aVarM146517a = companion.m146517a();
        AbstractC46506w0<TripsSaveItemAttributesInput> abstractC46506w0M116803a = C39102p1.m116803a(tripsPlan.getAttributes());
        String itemId = tripsPlan.getItemId();
        EnumC39121w pageLocation = tripsPlan.getPageLocation();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(pageLocation != null ? C39124x.m116887b(pageLocation) : null);
        TripsSubscriptionAttributesData subscriptionAttributes2 = tripsPlan.getSubscriptionAttributes();
        if (subscriptionAttributes2 != null) {
            tripsSubscriptionAttributesInputM116626a = C39057d2.m116626a(subscriptionAttributes2, setM72261c != null ? CollectionsKt.m123352q1(setM72261c) : null);
        } else {
            tripsSubscriptionAttributesInputM116626a = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(tripsSubscriptionAttributesInputM116626a);
        TripItem tripItem = tripsPlan.getTripItem();
        c21552i0.m63293i(new SaveItemToTripInput(new TripsPlanInput(abstractC46506w0M116803a, itemId, abstractC46506w0M146519c, null, null, abstractC46506w0M146519c2, companion.m146519c(tripItem != null ? new TripItemInput(null, null, null, tripItem.getTripItemId(), tripItem.getTripViewId(), null, 39, null) : null), 24, null), aVarM146517a, companion.m146519c(action.getTripId())));
    }

    /* renamed from: g */
    public final void m72265g(CreateTripFromItemAction action) {
        Map<String, String> mapM116620b;
        Set<String> setKeySet;
        TripsPlan saveItemInput = action.getSaveItemInput();
        if (saveItemInput == null) {
            return;
        }
        Set<GraphQLPairInput> setM72261c = m72261c(CollectionsKt.m123362v1(action.m72167d()));
        TripsSubscriptionAttributesInput tripsSubscriptionAttributesInputM116626a = null;
        if (setM72261c.isEmpty()) {
            setM72261c = null;
        }
        if (setM72261c == null) {
            return;
        }
        TripsSubscriptionAttributesData subscriptionAttributes = saveItemInput.getSubscriptionAttributes();
        Set<GraphQLPairInput> setM72261c2 = (subscriptionAttributes == null || (mapM116620b = subscriptionAttributes.m116620b()) == null || (setKeySet = mapM116620b.keySet()) == null) ? null : m72261c(setKeySet);
        List<InterfaceC26722a> listM72166c = action.m72166c();
        if (listM72166c != null) {
            m72266h(listM72166c);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(CollectionsKt.m123352q1(setM72261c));
        AbstractC46506w0<TripsSaveItemAttributesInput> abstractC46506w0M116803a = C39102p1.m116803a(saveItemInput.getAttributes());
        String itemId = saveItemInput.getItemId();
        EnumC39121w pageLocation = saveItemInput.getPageLocation();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(pageLocation != null ? C39124x.m116887b(pageLocation) : null);
        TripsSubscriptionAttributesData subscriptionAttributes2 = saveItemInput.getSubscriptionAttributes();
        if (subscriptionAttributes2 != null) {
            tripsSubscriptionAttributesInputM116626a = C39057d2.m116626a(subscriptionAttributes2, setM72261c2 != null ? CollectionsKt.m123352q1(setM72261c2) : null);
        }
        this.tripsService.m63293i(new SaveItemToTripInput(new TripsPlanInput(abstractC46506w0M116803a, itemId, abstractC46506w0M146519c2, null, null, companion.m146519c(tripsSubscriptionAttributesInputM116626a), null, 88, null), abstractC46506w0M146519c, companion.m146517a()));
    }

    /* renamed from: h */
    public final void m72266h(List<? extends InterfaceC26722a> inputAnalyticsList) {
        for (InterfaceC26722a interfaceC26722a : inputAnalyticsList) {
            if (interfaceC26722a instanceof TripsValidatedInputChangeAnalytics) {
                m72267i((TripsValidatedInputChangeAnalytics) interfaceC26722a);
            }
        }
    }

    /* renamed from: i */
    public final void m72267i(TripsValidatedInputChangeAnalytics inputAnalytics) {
        TripsInputItem<?> tripsInputItemM136785b = this.formProvider.m136785b(inputAnalytics.getEgdsElementId());
        if (tripsInputItemM136785b == null || Intrinsics.m123810e(tripsInputItemM136785b.m116633c(), inputAnalytics.getReferenceValue())) {
            return;
        }
        ClientSideAnalytics analytics = inputAnalytics.getAnalytics();
        InterfaceC74590v.a.m234672f(this.tracking, analytics.getReferrerID(), analytics.getLinkName(), null, null, 12, null);
    }

    /* renamed from: j */
    public final void m72268j(String url, EnumC24448j0 target) {
        if (url.length() > 0) {
            C80866a.m255859d(this.intentLauncher, this.context, url, target == EnumC24448j0.f86989d, false, false, false, 32, null);
        }
    }

    /* renamed from: k */
    public final a m72269k(AbstractC24458p.NavigateToViewAction navigateToViewAction) {
        int i14 = b.f87085a[navigateToViewAction.getViewType().ordinal()];
        if (i14 == 1 || i14 == 2) {
            return new a.Launch(true);
        }
        if (i14 != 3) {
            return a.b.f87084a;
        }
        return new a.Launch(navigateToViewAction.getDisplayMode() == yu3.f207030h);
    }

    public /* synthetic */ C24462t(ContextInput contextInput, Context context, C21552i0 c21552i0, InterfaceC74590v interfaceC74590v, C43389d c43389d, C43386a c43386a, C80866a c80866a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, context, c21552i0, interfaceC74590v, c43389d, c43386a, (i14 & 64) != 0 ? C80866a.f334067a : c80866a);
    }
}
