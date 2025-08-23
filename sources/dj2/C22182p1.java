package dj2;

import a03.InterfaceC0087n;
import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import az.ReviewUpvoteMutation;
import az.ReviewsSummaryQuery;
import ca3.C7810a;
import cd2.AbstractC7918j1;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import cd2.Resource;
import cd3.AbstractC7990d;
import cj2.C8289b;
import cj2.C8290c;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import cz.ReviewCategories;
import cz.ReviewHeader;
import dj2.C22182p1;
import du3.C23268a;
import gh2.AbstractC30062p;
import gh2.C29981c2;
import hh2.C32107e;
import java.util.List;
import jj2.C37002a;
import jj2.C37004c;
import kb2.TripsViewData;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C20513v1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateInput;
import md0.DestinationInput;
import md0.PaginationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.RoomInput;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p364jz.PrimaryPropertyCriteria;
import p408lh.PropertyLodgingCardQuery;
import p447nh.ReviewsSocialInteractionElement;
import p447nh.SocialInteractionElementAnalyticEvent;
import p497oy.LodgingCard;
import p556qy.ReviewsListQuery;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import pz2.EnumC61722i;
import pz2.InterfaceC61714a;
import pz2.InterfaceC61717d;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.AbstractC68185j;
import sy.ReviewItem;
import sy.ReviewsList;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: ReviewSocialInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a5\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aQ\u0010\u0017\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001as\u0010'\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u001c2#\b\u0002\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00020\u001e2#\b\u0002\u0010&\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00020\u001eH\u0001¢\u0006\u0004\b'\u0010(\u001ai\u0010-\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2#\b\u0002\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00020\u001e2#\b\u0002\u0010&\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00020\u001eH\u0001¢\u0006\u0004\b-\u0010.\u001a5\u00104\u001a\u00020\u00022\u000e\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010/2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0011022\u0006\u0010\u0015\u001a\u00020\u0011H\u0001¢\u0006\u0004\b4\u00105\u001a%\u00107\u001a\u00020\u00022\u0006\u00106\u001a\u0002002\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001102H\u0001¢\u0006\u0004\b7\u00108\u001a\u001f\u00109\u001a\u00020\u00022\u0006\u00106\u001a\u0002002\u0006\u0010\u0015\u001a\u00020\u0011H\u0001¢\u0006\u0004\b9\u0010:\u001a\u001d\u0010;\u001a\u00020\u00022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001102H\u0001¢\u0006\u0004\b;\u0010<¨\u0006@²\u0006\u0012\u0010>\u001a\b\u0012\u0004\u0012\u00020=0/8\nX\u008a\u0084\u0002²\u0006\u000e\u0010?\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lnh/l;", "reviewsSocialInteractionElement", "", "o0", "(Lnh/l;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "contextInput", "Lmd0/lw2;", "primaryPropertyCriteriaInput", "Lkotlin/Function0;", "onClose", "n0", "(Lmd0/u40;Lmd0/lw2;Lnh/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ln0/d3;", "Luz2/d;", "Ldj2/r;", "state", "", "propertyId", "Ldj2/t;", "viewModel", "disclaimerText", "toolbarHeader", "l0", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ldj2/t;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "data", "W", "(Ldj2/r;Ljava/lang/String;Ldj2/t;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lkb2/k2;", "Lkotlin/ParameterName;", "name", "tripsViewData", "onSaveTrip", "", "isLoading", "onLoading", "H", "(Ldj2/r;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Loy/c1;", "lodgingCard", "Landroid/content/Context;", "context", "N", "(Loy/c1;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Laz/e$c;", "propertyReviewSummaries", "Ln0/i1;", "moreInfoWebPageUrl", "L", "(Ljava/util/List;Ln0/i1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "propertyReviewSummary", "d0", "(Laz/e$c;Ln0/i1;Landroidx/compose/runtime/a;I)V", "U", "(Laz/e$c;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "E", "(Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lsy/lw$a;", "reviewsList", "disclaimerVisible", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.p1 */
/* loaded from: classes2.dex */
public final class C22182p1 {

    /* compiled from: ReviewSocialInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"dj2/p1$a", "Lpz2/d;", "", "getExperimentId", "()Ljava/lang/String;", "experimentId", "Lpz2/a;", "getBucketValue", "()Lpz2/a;", "bucketValue", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dj2.p1$a */
    public static final class a implements InterfaceC61717d {
        @Override // pz2.InterfaceC61717d
        public InterfaceC61714a getBucketValue() {
            return EnumC61722i.f245439f;
        }

        @Override // pz2.InterfaceC61717d
        public String getExperimentId() {
            return EnumC78671a.f322594y0.getId();
        }

        @Override // pz2.InterfaceC61717d
        public boolean isControl() {
            return InterfaceC61717d.a.m192510a(this);
        }

        @Override // pz2.InterfaceC61717d
        public boolean isVariant1() {
            return InterfaceC61717d.a.m192512c(this);
        }

        @Override // pz2.InterfaceC61717d
        public boolean isVariant2() {
            return InterfaceC61717d.a.m192513d(this);
        }

        @Override // pz2.InterfaceC61717d
        public boolean isVariant3() {
            return InterfaceC61717d.a.m192514e(this);
        }
    }

    /* compiled from: ReviewSocialInteraction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dj2.p1$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyReviewData f76641d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f76642e;

        /* renamed from: f */
        public final /* synthetic */ String f76643f;

        public b(PropertyReviewData propertyReviewData, InterfaceC53449i1<String> interfaceC53449i1, String str) {
            this.f76641d = propertyReviewData;
            this.f76642e = interfaceC53449i1;
            this.f76643f = str;
        }

        /* renamed from: a */
        public final void m65000a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-113797047, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewSocialInteraction.kt:348)");
            }
            C22182p1.m64938L(this.f76641d.m65009a(), this.f76642e, this.f76643f, interfaceC3048a, 48);
            C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48136D5(interfaceC3048a, C18518c.f60318b), 7, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m65000a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewSocialInteraction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dj2.p1$c */
    public static final class c implements Function1<AbstractC30062p, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C22192t f76644d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f76645e;

        /* renamed from: f */
        public final /* synthetic */ ReviewsList.Review f76646f;

        /* renamed from: g */
        public final /* synthetic */ int f76647g;

        public c(C22192t c22192t, ContextInput contextInput, ReviewsList.Review review, int i14) {
            this.f76644d = c22192t;
            this.f76645e = contextInput;
            this.f76646f = review;
            this.f76647g = i14;
        }

        /* renamed from: a */
        public final void m65001a(AbstractC30062p it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (this.f76644d.getIsSafeToDoUpVoteThisReview()) {
                C22192t.m65013r3(this.f76644d, this.f76646f.getReviewItem().getId(), new ReviewUpvoteMutation(this.f76645e, this.f76646f.getReviewItem().getId(), this.f76647g), null, 4, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC30062p abstractC30062p) {
            m65001a(abstractC30062p);
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: dj2.p1$d */
    public static final class d extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f76648d;

        /* renamed from: e */
        public final /* synthetic */ List f76649e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function2 function2, List list) {
            super(1);
            this.f76648d = function2;
            this.f76649e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f76648d.invoke(Integer.valueOf(i14), this.f76649e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: dj2.p1$e */
    public static final class e extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f76650d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List list) {
            super(1);
            this.f76650d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f76650d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: dj2.p1$f */
    public static final class f extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f76651d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1 f76652e;

        /* renamed from: f */
        public final /* synthetic */ C22192t f76653f;

        /* renamed from: g */
        public final /* synthetic */ String f76654g;

        /* renamed from: h */
        public final /* synthetic */ ContextInput f76655h;

        /* renamed from: i */
        public final /* synthetic */ List f76656i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list, InterfaceC53449i1 interfaceC53449i1, C22192t c22192t, String str, ContextInput contextInput, List list2) {
            super(4);
            this.f76651d = list;
            this.f76652e = interfaceC53449i1;
            this.f76653f = c22192t;
            this.f76654g = str;
            this.f76655h = contextInput;
            this.f76656i = list2;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            ReviewsList.Review review = (ReviewsList.Review) this.f76651d.get(i14);
            interfaceC3048a.mo12271u(-1398272265);
            int i17 = i16;
            ReviewItem reviewItem = review.getReviewItem();
            ReviewsListQuery.ReviewsExpando expando = ((C32107e) this.f76652e.getValue()).getExpando();
            boolean zContains = this.f76653f.m65025y3().contains(review.getReviewItem().getId());
            String str = this.f76654g;
            interfaceC3048a.mo12271u(1063284960);
            boolean zMo12203Q = ((((i17 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i17 & 48) == 32) | interfaceC3048a.mo12203Q(this.f76653f) | interfaceC3048a.mo12203Q(this.f76655h) | interfaceC3048a.mo12203Q(review);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(this.f76653f, this.f76655h, review, i14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C29981c2.m89524q0(reviewItem, expando, str, zContains, true, (Function1) objMo12199O, interfaceC3048a, ReviewItem.f282802w | 24576 | (ReviewsListQuery.ReviewsExpando.f252984c << 3), 0);
            interfaceC3048a.mo12271u(1063307603);
            if (i14 < this.f76656i.size() - 1) {
                C22141f0.m64842t(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ReviewSocialInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewSocialInteractionKt$ReviewResponseHandler$1$1", m123675f = "ReviewSocialInteraction.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.p1$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76657d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f76658e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f76659f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f76658e = c2738f2;
            this.f76659f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f76658e, this.f76659f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76657d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f76658e.m10805e() == EnumC2743g2.Hidden) {
                this.f76659f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewSocialInteraction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dj2.p1$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyReviewData>> f76660d;

        /* renamed from: e */
        public final /* synthetic */ String f76661e;

        /* renamed from: f */
        public final /* synthetic */ C22192t f76662f;

        /* renamed from: g */
        public final /* synthetic */ String f76663g;

        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC53426d3<? extends AbstractC76863d<PropertyReviewData>> interfaceC53426d3, String str, C22192t c22192t, String str2) {
            this.f76660d = interfaceC53426d3;
            this.f76661e = str;
            this.f76662f = c22192t;
            this.f76663g = str2;
        }

        /* renamed from: a */
        public final void m65002a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2085969553, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewResponseHandler.<anonymous>.<anonymous> (ReviewSocialInteraction.kt:273)");
            }
            AbstractC76863d<PropertyReviewData> value = this.f76660d.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(1504004440);
                C22182p1.m64949W((PropertyReviewData) ((AbstractC76863d.Success) value).mo240752a(), this.f76661e, this.f76662f, this.f76663g, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(1504305016);
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "LoadingTestTag");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18422e0.m45866b(AbstractC68185j.e.f272781i, null, null, interfaceC3048a, AbstractC68185j.e.f272782j, 6);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(1988177534);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1504787314);
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7571f(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null), "ErrorTestTag");
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                C8289b.m33985b(null, null, 0, interfaceC3048a, 0, 7);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m65002a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewSocialInteraction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dj2.p1$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f76664d;

        /* renamed from: e */
        public final /* synthetic */ PrimaryPropertyCriteriaInput f76665e;

        /* renamed from: f */
        public final /* synthetic */ ReviewsSocialInteractionElement f76666f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f76667g;

        public i(ContextInput contextInput, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, ReviewsSocialInteractionElement reviewsSocialInteractionElement, C20475j c20475j) {
            this.f76664d = contextInput;
            this.f76665e = primaryPropertyCriteriaInput;
            this.f76666f = reviewsSocialInteractionElement;
            this.f76667g = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m65004h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m65005g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1407863178, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewSocialInteraction.<anonymous>.<anonymous>.<anonymous> (ReviewSocialInteraction.kt:139)");
            }
            ContextInput contextInput = this.f76664d;
            PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = this.f76665e;
            ReviewsSocialInteractionElement reviewsSocialInteractionElement = this.f76666f;
            interfaceC3048a.mo12271u(1793402731);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f76667g);
            final C20475j c20475j = this.f76667g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dj2.q1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22182p1.i.m65004h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C22182p1.m64980n0(contextInput, primaryPropertyCriteriaInput, reviewsSocialInteractionElement, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m65005g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewSocialInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewSocialInteractionKt$ReviewSocialInteraction$5$1", m123675f = "ReviewSocialInteraction.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.p1$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76668d;

        /* renamed from: e */
        public final /* synthetic */ C22192t f76669e;

        /* renamed from: f */
        public final /* synthetic */ ReviewsListQuery f76670f;

        /* renamed from: g */
        public final /* synthetic */ PropertyLodgingCardQuery f76671g;

        /* renamed from: h */
        public final /* synthetic */ ReviewsSummaryQuery f76672h;

        /* renamed from: i */
        public final /* synthetic */ ReviewsSocialInteractionElement f76673i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C22192t c22192t, ReviewsListQuery reviewsListQuery, PropertyLodgingCardQuery propertyLodgingCardQuery, ReviewsSummaryQuery reviewsSummaryQuery, ReviewsSocialInteractionElement reviewsSocialInteractionElement, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f76669e = c22192t;
            this.f76670f = reviewsListQuery;
            this.f76671g = propertyLodgingCardQuery;
            this.f76672h = reviewsSummaryQuery;
            this.f76673i = reviewsSocialInteractionElement;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f76669e, this.f76670f, this.f76671g, this.f76672h, this.f76673i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76668d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C22192t c22192t = this.f76669e;
            ReviewsListQuery reviewsListQuery = this.f76670f;
            PropertyLodgingCardQuery propertyLodgingCardQuery = this.f76671g;
            ReviewsSummaryQuery reviewsSummaryQuery = this.f76672h;
            Integer maxReviews = this.f76673i.getMaxReviews();
            c22192t.m65021u3(reviewsListQuery, propertyLodgingCardQuery, reviewsSummaryQuery, maxReviews != null ? maxReviews.intValue() : 10);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: E */
    public static final void m64931E(@NotNull final InterfaceC53449i1<String> moreInfoWebPageUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(moreInfoWebPageUrl, "moreInfoWebPageUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(415185612);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(moreInfoWebPageUrl) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(415185612, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.MoreReviewInfoPopUp (ReviewSocialInteraction.kt:567)");
            }
            if (moreInfoWebPageUrl.getValue().length() > 0) {
                String value = moreInfoWebPageUrl.getValue();
                interfaceC3048aMo12172C.mo12271u(-2102735387);
                boolean z14 = (i15 & 14) == 4;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: dj2.q0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22182p1.m64932F(moreInfoWebPageUrl);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20513v1.m59823i(true, value, (Function0) objMo12199O, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22182p1.m64933G(moreInfoWebPageUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m64932F(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue("");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m64933G(InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64931E(interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a3  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64934H(@org.jetbrains.annotations.NotNull final dj2.PropertyReviewData r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, androidx.compose.p019ui.Modifier r19, kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj2.C22182p1.m64934H(dj2.r, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m64935I(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m64936J(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m64937K(PropertyReviewData propertyReviewData, String str, Modifier modifier, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64934H(propertyReviewData, str, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m64938L(final List<ReviewsSummaryQuery.PropertyReviewSummary> list, @NotNull final InterfaceC53449i1<String> moreInfoWebPageUrl, @NotNull final String disclaimerText, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(moreInfoWebPageUrl, "moreInfoWebPageUrl");
        Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1740455638);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(moreInfoWebPageUrl) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(disclaimerText) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1740455638, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.PropertyReviewSummaryComponent (ReviewSocialInteraction.kt:480)");
            }
            if (list != null) {
                for (ReviewsSummaryQuery.PropertyReviewSummary propertyReviewSummary : list) {
                    int i16 = ReviewsSummaryQuery.PropertyReviewSummary.f30425d;
                    m64960d0(propertyReviewSummary, moreInfoWebPageUrl, interfaceC3048aMo12172C, (i15 & 112) | i16);
                    C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                    m64947U(propertyReviewSummary, disclaimerText, interfaceC3048aMo12172C, i16 | ((i15 >> 3) & 112));
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22182p1.m64939M(list, moreInfoWebPageUrl, disclaimerText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m64939M(List list, InterfaceC53449i1 interfaceC53449i1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64938L(list, interfaceC53449i1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019b  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64940N(@org.jetbrains.annotations.NotNull final p497oy.LodgingCard r20, @org.jetbrains.annotations.NotNull final android.content.Context r21, kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r22, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj2.C22182p1.m64940N(oy.c1, android.content.Context, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m64941O(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m64942P(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m64943Q(Context context, LodgingCardData it) {
        Resource resource;
        Intrinsics.checkNotNullParameter(it, "it");
        CardLinkData cardLink = it.getCardLink();
        C8290c.m33987b(C8290c.f42521a, context, String.valueOf((cardLink == null || (resource = cardLink.getResource()) == null) ? null : resource.getValue()), false, false, false, false, false, 124, null);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m64944R(Function1 function1, Function1 function12, AbstractC7918j1.l0 interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        function1.invoke(Boolean.FALSE);
        function12.invoke(interaction.getTripsViewData());
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m64945S(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m64946T(LodgingCard lodgingCard, Context context, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64940N(lodgingCard, context, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m64947U(@NotNull final ReviewsSummaryQuery.PropertyReviewSummary propertyReviewSummary, @NotNull final String disclaimerText, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(propertyReviewSummary, "propertyReviewSummary");
        Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-756589608);
        int i15 = (i14 & 6) == 0 ? ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(propertyReviewSummary) : interfaceC3048aMo12172C.mo12203Q(propertyReviewSummary) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(disclaimerText) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-756589608, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewCategoriesAndDisclaimer (ReviewSocialInteraction.kt:545)");
            }
            List<ReviewCategories.ReviewSummaryDetail> listM61502a = propertyReviewSummary.getReviewSummary().getReviewCategories().m61502a();
            interfaceC3048aMo12172C.mo12271u(906099991);
            if (listM61502a != null) {
                for (ReviewCategories.ReviewSummaryDetail reviewSummaryDetail : listM61502a) {
                    C22141f0.m64844v(reviewSummaryDetail.getLabel(), reviewSummaryDetail.getFormattedRatingOutOfMaxA11y().getValue(), reviewSummaryDetail.getFormattedRatingOutOfMaxA11y().getAccessibilityLabel(), reviewSummaryDetail.getRatingPercentage(), interfaceC3048aMo12172C, 0);
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            if (propertyReviewSummary.getReviewSummary().getReviewHeader().getReviewDisclaimer() != null) {
                C18465v0.m46468a(disclaimerText, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(companion, "reviewSummeryDisclaimerTestTag"), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 384 | (AbstractC52073a.c.f208127f << 3), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22182p1.m64948V(propertyReviewSummary, disclaimerText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m64948V(ReviewsSummaryQuery.PropertyReviewSummary propertyReviewSummary, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64947U(propertyReviewSummary, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m64949W(@NotNull final PropertyReviewData data, @NotNull final String propertyId, @NotNull final C22192t viewModel, @NotNull final String disclaimerText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        int i17;
        C18518c c18518c;
        InterfaceC53449i1 interfaceC53449i1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2079537703);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(disclaimerText) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2079537703, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewComponent (ReviewSocialInteraction.kt:322)");
            }
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1530930221);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(new C32107e(null, null, null, null, 0, null, null, false, null, null, false, null, null, false, null, 32767, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1530927773);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.m65020t3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(-1530923371);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1530921082);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "ReviewScreenTestTag");
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            Modifier modifierMo7547a = C2044s.f10280a.mo7547a(companion2, 1.0f, true);
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierMo7547a, c18518c2.m48128C5(interfaceC3048aMo12172C, i18), c18518c2.m48128C5(interfaceC3048aMo12172C, i18), c18518c2.m48128C5(interfaceC3048aMo12172C, i18), c18518c2.m48112A5(interfaceC3048aMo12172C, i18));
            interfaceC3048aMo12172C.mo12271u(-753359772);
            int i19 = i15 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c) | interfaceC3048aMo12172C.mo12203Q(viewModel) | (i19 == 32) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                i16 = i18;
                i17 = i15;
                c18518c = c18518c2;
                Function1 function1 = new Function1() { // from class: dj2.m1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22182p1.m64951Y(data, interfaceC53449i13, disclaimerText, interfaceC53426d3M242495c, interfaceC53449i12, viewModel, propertyId, contextInputM209675E, (InterfaceC2252x) obj);
                    }
                };
                interfaceC53449i1 = interfaceC53449i13;
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O5 = function1;
            } else {
                c18518c = c18518c2;
                i16 = i18;
                i17 = i15;
                interfaceC53449i1 = interfaceC53449i13;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c3 = c18518c;
            C2080b.m7739a(modifierM7351n, null, null, false, null, null, null, false, (Function1) objMo12199O5, interfaceC3048aMo12172C, 0, 254);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion2, 0.0f, 1, null), companion3.m12798a(), false, 2, null);
            interfaceC3048aMo12172C.mo12271u(-753288354);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: dj2.n1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22182p1.m64954a0(interfaceC53449i14, (TripsViewData) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            Function1 function12 = (Function1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-753291916);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: dj2.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22182p1.m64956b0(interfaceC53449i15, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            m64934H(data, propertyId, modifierM7561E, function12, (Function1) objMo12199O7, interfaceC3048aMo12172C, i19 | (i17 & 14) | 28032, 0);
            interfaceC3048aMo12172C.mo12244l();
            C22141f0.m64846x(interfaceC53449i15, interfaceC53449i14, C1998d1.m7352o(c2024l.mo7508d(companion2, companion3.m12799b()), 0.0f, 0.0f, 0.0f, c18518c3.m48509y5(interfaceC3048aMo12172C, i16), 7, null), interfaceC3048aMo12172C, 54, 0);
            m64931E(interfaceC53449i1, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22182p1.m64958c0(data, propertyId, viewModel, disclaimerText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final List<ReviewsList.Review> m64950X(InterfaceC53426d3<? extends List<ReviewsList.Review>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: Y */
    public static final Unit m64951Y(PropertyReviewData propertyReviewData, InterfaceC53449i1 interfaceC53449i1, String str, InterfaceC53426d3 interfaceC53426d3, InterfaceC53449i1 interfaceC53449i12, C22192t c22192t, String str2, ContextInput contextInput, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-113797047, true, new b(propertyReviewData, interfaceC53449i1, str)), 3, null);
        List<ReviewsList.Review> listM64950X = m64950X(interfaceC53426d3);
        LazyColumn.mo7967j(listM64950X.size(), new d(new Function2() { // from class: dj2.s0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C22182p1.m64952Z(((Integer) obj).intValue(), (ReviewsList.Review) obj2);
            }
        }, listM64950X), new e(listM64950X), C76975c.m241306c(-1091073711, true, new f(listM64950X, interfaceC53449i12, c22192t, str2, contextInput, listM64950X)));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Object m64952Z(int i14, ReviewsList.Review item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getReviewItem().getId();
    }

    /* renamed from: a0 */
    public static final Unit m64954a0(InterfaceC53449i1 interfaceC53449i1, TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m64956b0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m64958c0(PropertyReviewData propertyReviewData, String str, C22192t c22192t, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64949W(propertyReviewData, str, c22192t, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ba  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64960d0(@org.jetbrains.annotations.NotNull final az.ReviewsSummaryQuery.PropertyReviewSummary r28, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj2.C22182p1.m64960d0(az.e$c, n0.i1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: e0 */
    public static final boolean m64962e0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f0 */
    public static final void m64964f0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g0 */
    public static final Unit m64966g0(ReviewsSummaryQuery.PropertyReviewSummary propertyReviewSummary, InterfaceC53449i1 interfaceC53449i1) {
        ReviewHeader.Link link;
        ReviewHeader.Uri uri;
        String value;
        ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl = propertyReviewSummary.getReviewSummary().getReviewHeader().getReviewDisclaimerUrl();
        if (reviewDisclaimerUrl != null && (link = reviewDisclaimerUrl.getLink()) != null && (uri = link.getUri()) != null && (value = uri.getValue()) != null) {
            interfaceC53449i1.setValue(value);
        }
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m64968h0(InterfaceC53449i1 interfaceC53449i1) {
        m64964f0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m64970i0(InterfaceC53449i1 interfaceC53449i1) {
        m64964f0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m64972j0(InterfaceC53449i1 interfaceC53449i1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        interfaceC53449i1.setValue(url);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m64974k0(ReviewsSummaryQuery.PropertyReviewSummary propertyReviewSummary, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64960d0(propertyReviewSummary, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m64976l0(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<PropertyReviewData>> state, @NotNull final Function0<Unit> onClose, @NotNull final String propertyId, @NotNull final C22192t viewModel, @NotNull final String disclaimerText, @NotNull final String toolbarHeader, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
        Intrinsics.checkNotNullParameter(toolbarHeader, "toolbarHeader");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(252685516);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(disclaimerText) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(toolbarHeader) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(252685516, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewResponseHandler (ReviewSocialInteraction.kt:252)");
            }
            int i16 = i15;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, true, interfaceC3048aMo12172C, 3078, 6);
            EnumC2743g2 enumC2743g2M10805e = c2738f2M10779j.m10805e();
            interfaceC3048aMo12172C.mo12271u(436241385);
            boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(c2738f2M10779j, onClose, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(enumC2743g2M10805e, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C87004d.m273024e(new AbstractC7990d.e(toolbarHeader, onClose, null, EnumC54971t.f217476f, null, null, false, C76975c.m241308e(-2085969553, true, new h(state, propertyId, viewModel, disclaimerText), interfaceC3048aMo12172C, 54), 52, null), null, c2738f2M10779j, true, false, false, null, interfaceC3048a2, 224256 | AbstractC7990d.e.f41035o | (C2738f2.f14586e << 6), 66);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22182p1.m64978m0(state, onClose, propertyId, viewModel, disclaimerText, toolbarHeader, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m64978m0(InterfaceC53426d3 interfaceC53426d3, Function0 function0, String str, C22192t c22192t, String str2, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64976l0(interfaceC53426d3, function0, str, c22192t, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m64980n0(@NotNull final ContextInput contextInput, @NotNull final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, @NotNull final ReviewsSocialInteractionElement reviewsSocialInteractionElement, @NotNull final Function0<Unit> onClose, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ReviewsSummaryQuery reviewsSummaryQuery;
        PropertyLodgingCardQuery propertyLodgingCardQuery;
        ReviewsListQuery reviewsListQuery;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(primaryPropertyCriteriaInput, "primaryPropertyCriteriaInput");
        Intrinsics.checkNotNullParameter(reviewsSocialInteractionElement, "reviewsSocialInteractionElement");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1996481046);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contextInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(primaryPropertyCriteriaInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewsSocialInteractionElement) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1996481046, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewSocialInteraction (ReviewSocialInteraction.kt:195)");
            }
            PropertySearchCriteriaInput propertySearchCriteriaInput = new PropertySearchCriteriaInput(primaryPropertyCriteriaInput, null, 2, null);
            String propertyId = reviewsSocialInteractionElement.getPropertyId();
            if (propertyId == null) {
                propertyId = "";
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            Integer maxReviews = reviewsSocialInteractionElement.getMaxReviews();
            ReviewsListQuery reviewsListQuery2 = new ReviewsListQuery(contextInput, propertyId, new PaginationInput(companion.m146518b(Integer.valueOf(maxReviews != null ? maxReviews.intValue() : 10)), null, 2, null), propertySearchCriteriaInput);
            ReviewsSummaryQuery reviewsSummaryQuery2 = new ReviewsSummaryQuery(contextInput, propertyId, propertySearchCriteriaInput, false);
            int i16 = i15;
            String str = propertyId;
            PropertyLodgingCardQuery propertyLodgingCardQuery2 = new PropertyLodgingCardQuery(contextInput, null, null, null, primaryPropertyCriteriaInput.getDestination(), null, null, null, null, null, null, null, null, 8174, null);
            int i17 = ReviewsListQuery.f252968f;
            InterfaceC0087n interfaceC0087nM209699x = C66892f0.m209699x(reviewsListQuery2, null, false, false, interfaceC3048aMo12172C, i17, 14);
            InterfaceC0087n interfaceC0087nM209699x2 = C66892f0.m209699x(propertyLodgingCardQuery2, null, false, false, interfaceC3048aMo12172C, 0, 14);
            int i18 = ReviewsSummaryQuery.f30419f;
            C22192t c22192t = new C22192t(interfaceC0087nM209699x, interfaceC0087nM209699x2, C66892f0.m209699x(reviewsSummaryQuery2, null, false, false, interfaceC3048aMo12172C, i18, 14));
            interfaceC3048aMo12172C.mo12271u(7013141);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c22192t) | interfaceC3048aMo12172C.mo12203Q(reviewsListQuery2) | interfaceC3048aMo12172C.mo12203Q(propertyLodgingCardQuery2) | interfaceC3048aMo12172C.mo12203Q(reviewsSummaryQuery2) | interfaceC3048aMo12172C.mo12203Q(reviewsSocialInteractionElement);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                reviewsSummaryQuery = reviewsSummaryQuery2;
                propertyLodgingCardQuery = propertyLodgingCardQuery2;
                j jVar = new j(c22192t, reviewsListQuery2, propertyLodgingCardQuery, reviewsSummaryQuery, reviewsSocialInteractionElement, null);
                reviewsListQuery = reviewsListQuery2;
                interfaceC3048aMo12172C.mo12187I(jVar);
                objMo12199O = jVar;
            } else {
                reviewsListQuery = reviewsListQuery2;
                propertyLodgingCardQuery = propertyLodgingCardQuery2;
                reviewsSummaryQuery = reviewsSummaryQuery2;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167425e(reviewsListQuery, propertyLodgingCardQuery, reviewsSummaryQuery, (Function2) objMo12199O, interfaceC3048aMo12172C, i17 | (i18 << 6));
            InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(c22192t.getState(), new AbstractC76863d.Loading(null, null, 2, null), null, null, null, interfaceC3048aMo12172C, AbstractC76863d.Loading.f311903g << 3, 14);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            String disclaimerText = reviewsSocialInteractionElement.getDisclaimerText();
            if (disclaimerText == null) {
                disclaimerText = "Most relevant reviews";
            }
            String str2 = disclaimerText;
            String toolbarHeader = reviewsSocialInteractionElement.getToolbarHeader();
            if (toolbarHeader == null) {
                toolbarHeader = "Guest Reviews";
            }
            m64976l0(interfaceC53426d3M242494b, onClose, str, c22192t, str2, toolbarHeader, interfaceC3048a2, (i16 >> 6) & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22182p1.m64990s0(contextInput, primaryPropertyCriteriaInput, reviewsSocialInteractionElement, onClose, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final void m64982o0(@NotNull final ReviewsSocialInteractionElement reviewsSocialInteractionElement, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(reviewsSocialInteractionElement, "reviewsSocialInteractionElement");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(533655845);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(reviewsSocialInteractionElement) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(533655845, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ReviewSocialInteraction (ReviewSocialInteraction.kt:103)");
            }
            final C37004c c37004c = new C37004c(C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())));
            ReviewsSocialInteractionElement.Analytics analytics = reviewsSocialInteractionElement.getAnalytics();
            final SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent = analytics != null ? analytics.getSocialInteractionElementAnalyticEvent() : null;
            interfaceC3048aMo12172C.mo12271u(6864798);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            ReviewsSocialInteractionElement.PropertySearchCriteria propertySearchCriteria = reviewsSocialInteractionElement.getPropertySearchCriteria();
            PrimaryPropertyCriteria primaryPropertyCriteria = propertySearchCriteria != null ? propertySearchCriteria.getPrimaryPropertyCriteria() : null;
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            List<RoomInput> listM65008c = C22183q.m65008c(primaryPropertyCriteria);
            DateInput dateInputM65006a = C22183q.m65006a(primaryPropertyCriteria);
            DateInput dateInputM65007b = C22183q.m65007b(primaryPropertyCriteria);
            PropertyDateRangeInput propertyDateRangeInput = (dateInputM65006a == null || dateInputM65007b == null) ? null : new PropertyDateRangeInput(dateInputM65006a, dateInputM65007b);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            String propertyId = reviewsSocialInteractionElement.getPropertyId();
            Intrinsics.m123812g(propertyId);
            final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = new PrimaryPropertyCriteriaInput(companion.m146518b(propertyDateRangeInput), new DestinationInput(null, null, null, null, companion.m146518b(C41062e.m123518e(propertyId)), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null), null, listM65008c, 4, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "reviewAction");
            interfaceC3048aMo12172C.mo12271u(6901939);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E) | interfaceC3048aMo12172C.mo12203Q(primaryPropertyCriteriaInput) | interfaceC3048aMo12172C.mo12203Q(reviewsSocialInteractionElement) | interfaceC3048aMo12172C.mo12268t(socialInteractionElementAnalyticEvent) | interfaceC3048aMo12172C.mo12203Q(c37004c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: dj2.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22182p1.m64992t0(c20475j, socialInteractionElementAnalyticEvent, contextInputM209675E, primaryPropertyCriteriaInput, reviewsSocialInteractionElement, c37004c);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(6933425);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(reviewsSocialInteractionElement);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: dj2.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C22182p1.m64994u0(reviewsSocialInteractionElement, (InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM6657c, true, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "reviewsBadge");
            interfaceC3048aMo12172C.mo12271u(-1759757042);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: dj2.h1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C22182p1.m64984p0((InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C7810a.m32195a(new AbstractC77610d.Standard(C37002a.m110540a(reviewsSocialInteractionElement.getPrimaryIcon().getOnEGDSStandardBadge().getTheme()), EnumC77608b.f316457k), C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O3), reviewsSocialInteractionElement.getPrimaryIcon().getOnEGDSStandardBadge().getText(), null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e, 24);
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a3 = C3519q2.m15206a(companion2, "reviewLabel");
            interfaceC3048aMo12172C.mo12271u(-1759739698);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion4.m12453a()) {
                objMo12199O4 = new Function1() { // from class: dj2.i1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C22182p1.m64986q0((InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(reviewsSocialInteractionElement.getPrimaryText(), new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C77028m.m241495c(modifierM15206a3, (Function1) objMo12199O4), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            interfaceC3048a3.mo12244l();
            interfaceC3048a2 = interfaceC3048a3;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                interfaceC3048a2 = interfaceC3048a3;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C22182p1.m64988r0(reviewsSocialInteractionElement, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m64984p0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m64986q0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m64988r0(ReviewsSocialInteractionElement reviewsSocialInteractionElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64982o0(reviewsSocialInteractionElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m64990s0(ContextInput contextInput, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, ReviewsSocialInteractionElement reviewsSocialInteractionElement, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64980n0(contextInput, primaryPropertyCriteriaInput, reviewsSocialInteractionElement, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m64992t0(C20475j c20475j, SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent, ContextInput contextInput, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, ReviewsSocialInteractionElement reviewsSocialInteractionElement, C37004c c37004c) {
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(-1407863178, true, new i(contextInput, primaryPropertyCriteriaInput, reviewsSocialInteractionElement, c20475j)), 0, 5, null), false, false, 2, null);
        if (socialInteractionElementAnalyticEvent != null) {
            c37004c.m110566r("Travel Video", socialInteractionElementAnalyticEvent.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m64994u0(ReviewsSocialInteractionElement reviewsSocialInteractionElement, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(semantics, reviewsSocialInteractionElement.getAccessibility());
        return Unit.f159932a;
    }
}
