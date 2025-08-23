package lt2;

import a60.TripsUITabContentEmpty;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b50.TripsUITextAvatar;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ge.EgdsParagraph;
import iw2.C35696j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k90.TripsUIComment;
import k90.TripsUICommentMenu;
import k90.TripsUIComments;
import k90.TripsUICommentsList;
import k90.TripsUIPostCommentSection;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import lt2.C45284a0;
import md0.io0;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import mt2.C53166e;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62940u;
import rz2.C66903q;
import s72.C68042r;
import sb3.AbstractC68185j;
import tv2.AbstractC74249l0;
import tv2.C74238g;
import tv2.C74241h0;
import tv2.C74254o;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import vw2.C78490m;
import wb3.AbstractC79142e;
import x50.TripsUIMenu;
import xv3.InterfaceC84103o0;
import za2.C86982b;

/* compiled from: TripsCommentsView.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001aW\u0010\f\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u00052\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\b\u0012\u0004\u0012\u00020\u00140\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u001a\u001a\u00020\u0002*\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0019\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010#\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\"\u001a\u0010(\u001a\u0004\u0018\u00010%*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0018\u0010,\u001a\u00020)*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u001a\u00102\u001a\u0004\u0018\u00010/*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\"\u001a\u00106\u001a\u0004\u0018\u000103*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00068²\u0006\u000e\u00107\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lk90/n;", "content", "", "G", "(Lk90/n;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "", "Lk90/a;", "commentResponseSignalBlock", "", "mutationSignalBlock", "deleteCommentSignalBlock", "D", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "description", "R", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "T", "(Landroidx/compose/runtime/a;I)V", "Lk90/g0$a;", "a0", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/compose/foundation/layout/q;", "comments", "scrollToBottom", "z", "(Landroidx/compose/foundation/layout/q;Ljava/util/List;ZLandroidx/compose/runtime/a;I)V", "comment", "s", "(Lk90/a;Landroidx/compose/runtime/a;I)V", "Lxv3/o0;", "coroutineScope", "Lcq1/j;", "bottomSheetDialogHelper", "x", "(Lk90/a;Lxv3/o0;Lcq1/j;Landroidx/compose/runtime/a;I)V", "Lke/l;", "V", "(Lk90/n;)Lke/l;", "analytics", "Lk90/r1;", "X", "(Lk90/n;)Lk90/r1;", "tripsUIPostCommentSection", "W", "(Lk90/n;)Ljava/util/List;", "La60/b;", "Y", "(Lk90/n;)La60/b;", "tripsUITabContentEmpty", "Lb50/c;", "Z", "(Lk90/a;)Lb50/c;", "tripsUITextAvatar", "displayLoader", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lt2.a0 */
/* loaded from: classes2.dex */
public final class C45284a0 {

    /* compiled from: TripsCommentsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.commentsAndVotes.comments.TripsCommentsViewKt$CommentItem$2$1", m123675f = "TripsCommentsView.kt", m123676l = {237}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: lt2.a0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f181985d;

        /* renamed from: e */
        public /* synthetic */ Object f181986e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIComment f181987f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f181988g;

        /* renamed from: h */
        public final /* synthetic */ C20475j f181989h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f181990i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TripsUIComment tripsUIComment, InterfaceC74590v interfaceC74590v, C20475j c20475j, InterfaceC84103o0 interfaceC84103o0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f181987f = tripsUIComment;
            this.f181988g = interfaceC74590v;
            this.f181989h = c20475j;
            this.f181990i = interfaceC84103o0;
        }

        /* renamed from: n */
        public static final Unit m143060n(TripsUIComment tripsUIComment, InterfaceC74590v interfaceC74590v, C20475j c20475j, InterfaceC84103o0 interfaceC84103o0, C21061g c21061g) {
            TripsUIComment.Menu menu;
            TripsUICommentMenu tripsUICommentMenu;
            List<TripsUICommentMenu.Item> listM116214a;
            TripsUICommentMenu tripsUICommentMenu2;
            TripsUICommentMenu.Menu menu2;
            TripsUIComment.Menu menu3 = tripsUIComment.getMenu();
            TripsUIMenu tripsUIMenu = (menu3 == null || (tripsUICommentMenu2 = menu3.getTripsUICommentMenu()) == null || (menu2 = tripsUICommentMenu2.getMenu()) == null) ? null : menu2.getTripsUIMenu();
            if ((tripsUIMenu != null ? C35696j.m106774l(tripsUIMenu) : null) != null && (menu = tripsUIComment.getMenu()) != null && (tripsUICommentMenu = menu.getTripsUICommentMenu()) != null && (listM116214a = tripsUICommentMenu.m116214a()) != null) {
                List<TripsUICommentMenu.Item> list = listM116214a.isEmpty() ? null : listM116214a;
                if (list != null) {
                    C68042r.m213549l(interfaceC74590v, C35696j.m106773k(tripsUIMenu));
                    C53166e.m166827h(c20475j, list, interfaceC84103o0);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f181987f, this.f181988g, this.f181989h, this.f181990i, continuation);
            aVar.f181986e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f181985d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f181986e;
                final TripsUIComment tripsUIComment = this.f181987f;
                final InterfaceC74590v interfaceC74590v = this.f181988g;
                final C20475j c20475j = this.f181989h;
                final InterfaceC84103o0 interfaceC84103o0 = this.f181990i;
                Function1 function1 = new Function1() { // from class: lt2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C45284a0.a.m143060n(tripsUIComment, interfaceC74590v, c20475j, interfaceC84103o0, (C21061g) obj2);
                    }
                };
                this.f181985d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, function1, null, null, this, 13, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsCommentsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.commentsAndVotes.comments.TripsCommentsViewKt$CommentList$1$1", m123675f = "TripsCommentsView.kt", m123676l = {198, 200}, m123677m = "invokeSuspend")
    /* renamed from: lt2.a0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f181991d;

        /* renamed from: e */
        public final /* synthetic */ boolean f181992e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f181993f;

        /* renamed from: g */
        public final /* synthetic */ List<TripsUIComment> f181994g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, LazyListState lazyListState, List<TripsUIComment> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f181992e = z14;
            this.f181993f = lazyListState;
            this.f181994g = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f181992e, this.f181993f, this.f181994g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        
            if (androidx.compose.foundation.lazy.LazyListState.m7693h(r4, 0, 0, r10, 2, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (androidx.compose.foundation.lazy.LazyListState.m7693h(r1, r10, 0, r10, 2, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f181991d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L17:
                kotlin.ResultKt.m122984b(r11)
                goto L49
            L1b:
                kotlin.ResultKt.m122984b(r11)
                boolean r11 = r10.f181992e
                if (r11 == 0) goto L32
                androidx.compose.foundation.lazy.LazyListState r4 = r10.f181993f
                r10.f181991d = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r10 = androidx.compose.foundation.lazy.LazyListState.m7693h(r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L49
                goto L48
            L32:
                r4 = r10
                androidx.compose.foundation.lazy.LazyListState r1 = r4.f181993f
                java.util.List<k90.a> r10 = r4.f181994g
                int r10 = r10.size()
                int r10 = r10 - r3
                r4.f181991d = r2
                r3 = 0
                r5 = 2
                r6 = 0
                r2 = r10
                java.lang.Object r10 = androidx.compose.foundation.lazy.LazyListState.m7693h(r1, r2, r3, r4, r5, r6)
                if (r10 != r0) goto L49
            L48:
                return r0
            L49:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: lt2.C45284a0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: lt2.a0$c */
    public static final class c extends Lambda implements Function1 {

        /* renamed from: d */
        public static final c f181995d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((TripsUIComment) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(TripsUIComment tripsUIComment) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: lt2.a0$d */
    public static final class d extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f181996d;

        /* renamed from: e */
        public final /* synthetic */ List f181997e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function1 function1, List list) {
            super(1);
            this.f181996d = function1;
            this.f181997e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f181996d.invoke(this.f181997e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: lt2.a0$e */
    public static final class e extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f181998d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List list) {
            super(4);
            this.f181998d = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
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
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            TripsUIComment tripsUIComment = (TripsUIComment) this.f181998d.get(i14);
            interfaceC3048a.mo12271u(-1475572857);
            C45284a0.m143051s(tripsUIComment, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TripsCommentsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.commentsAndVotes.comments.TripsCommentsViewKt$TripsCommentsView$5$1", m123675f = "TripsCommentsView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lt2.a0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f181999d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f182000e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIComments f182001f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC74590v interfaceC74590v, TripsUIComments tripsUIComments, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f182000e = interfaceC74590v;
            this.f182001f = tripsUIComments;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f182000e, this.f182001f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f181999d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f182000e, C45284a0.m143027V(this.f182001f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m143006A(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 3.0f);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m143007B(List list, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.mo7967j(list.size(), null, new d(c.f181995d, list), C76975c.m241306c(-632812321, true, new e(list)));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m143008C(InterfaceC2039q interfaceC2039q, List list, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143058z(interfaceC2039q, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m143009D(final Function1<? super List<TripsUIComment>, Unit> function1, final Function1<? super Boolean, Unit> function12, final Function1<? super List<TripsUIComment>, Unit> function13, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(11048925);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(11048925, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.comments.SubscribeToCommentSignals (TripsCommentsView.kt:144)");
            }
            KClass[] kClassArr = {Reflection.m123839c(C74241h0.class), Reflection.m123839c(C74273y.class), Reflection.m123839c(C74254o.class)};
            interfaceC3048aMo12172C.mo12271u(1908991566);
            boolean z14 = ((i15 & 14) == 4) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lt2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143010E(function1, function12, function13, (AbstractC74249l0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C74238g.m233964b(kClassArr, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lt2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45284a0.m143011F(function1, function12, function13, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m143010E(Function1 function1, Function1 function12, Function1 function13, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74241h0) {
            function1.invoke(((C74241h0) signal).getPayload().m68259a());
        } else if (signal instanceof C74273y) {
            function12.invoke(Boolean.valueOf(((C74273y) signal).getPayload() instanceof InterfaceC74271w0.c));
        } else if (signal instanceof C74254o) {
            function13.invoke(((C74254o) signal).getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m143011F(Function1 function1, Function1 function12, Function1 function13, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143009D(function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m143012G(@NotNull final TripsUIComments content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2044s c2044s;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1422715836);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1422715836, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.comments.TripsCommentsView (TripsCommentsView.kt:74)");
            }
            interfaceC3048aMo12172C.mo12271u(-1058555435);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(m143033a0(m143028W(content)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object systemService = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getApplicationContext().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            boolean zIsEnabled = accessibilityManager.isEnabled();
            interfaceC3048aMo12172C.mo12271u(-1058545079);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(!zIsEnabled), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1058541441);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: lt2.h
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z14) {
                        C45284a0.m143017L(interfaceC53449i12, z14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            accessibilityManager.addAccessibilityStateChangeListener((AccessibilityManager.AccessibilityStateChangeListener) objMo12199O3);
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-1058537609);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1058534238);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: lt2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143020O(interfaceC53449i1, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1058530785);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: lt2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143013H(interfaceC53449i13, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            Function1 function12 = (Function1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1058528216);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: lt2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143014I(interfaceC53449i1, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            m143009D(function1, function12, (Function1) objMo12199O7, interfaceC3048aMo12172C, 438);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1058524346);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(content);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new f(interfaceC74590vM234673a, content, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O8, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1058519888);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = new Function1() { // from class: lt2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143015J((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7571f, false, (Function1) objMo12199O9, 1, null), "TripsCommentsSection");
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            TripsUIComments.DisclaimerBanner disclaimerBanner = content.getDisclaimerBanner();
            interfaceC3048aMo12172C.mo12271u(216186322);
            if (disclaimerBanner != null) {
                m143023R(disclaimerBanner.getTripsUIMessagingBannerCard().getTripsUIMessagingCard().getPrimary(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (((List) interfaceC53449i1.getValue()).isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(-1888020255);
                TripsUITabContentEmpty tripsUITabContentEmptyM143030Y = m143030Y(content);
                if (tripsUITabContentEmptyM143030Y == null) {
                    c2044s = c2044s2;
                } else {
                    Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s2, C2043r1.m7573h(companion2, 0.0f, 1, null), 1.0f, false, 2, null);
                    c2044s = c2044s2;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7546b);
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    C78490m.m246414b(tripsUITabContentEmptyM143030Y, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12244l();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                c2044s = c2044s2;
                interfaceC3048aMo12172C.mo12271u(-1887721911);
                m143058z(c2044s, (List) interfaceC53449i1.getValue(), ((Boolean) interfaceC53449i12.getValue()).booleanValue(), interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(216204158);
            if (m143018M(interfaceC53449i13)) {
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C1998d1.m7352o(C3519q2.m15206a(c2044s.mo7548c(companion2, companion3.m12804g()), "loadingSpinner"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            m143025T(interfaceC3048aMo12172C, 0);
            C45290g.m143067g(m143029X(content), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lt2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45284a0.m143016K(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m143013H(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m143019N(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m143014I(InterfaceC53449i1 interfaceC53449i1, List updatedCommentsList) {
        Intrinsics.checkNotNullParameter(updatedCommentsList, "updatedCommentsList");
        interfaceC53449i1.setValue(updatedCommentsList);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m143015J(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m143016K(TripsUIComments tripsUIComments, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143012G(tripsUIComments, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m143017L(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(!z14));
    }

    /* renamed from: M */
    public static final boolean m143018M(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: N */
    public static final void m143019N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public static final Unit m143020O(InterfaceC53449i1 interfaceC53449i1, List incomingComments) {
        Intrinsics.checkNotNullParameter(incomingComments, "incomingComments");
        interfaceC53449i1.setValue(incomingComments);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m143023R(@NotNull String description, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        Intrinsics.checkNotNullParameter(description, "description");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1964661772);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(description) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = description;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1964661772, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.comments.banner (TripsCommentsView.kt:168)");
            }
            str = description;
            C18432h.m45947j(C3519q2.m15206a(Modifier.INSTANCE, "DisclaimerBanner"), AbstractC79142e.a.f325978b, null, str, null, null, null, interfaceC3048aMo12172C, (AbstractC79142e.a.f325979c << 3) | 6 | ((i15 << 9) & 7168), 116);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lt2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45284a0.m143024S(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m143024S(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143023R(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m143025T(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1711748590);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1711748590, i14, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.comments.divider (TripsCommentsView.kt:177)");
            }
            C18452r.m46347a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, 0.0f, 3, null), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lt2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45284a0.m143026U(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m143026U(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143025T(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final ClientSideAnalytics m143027V(TripsUIComments tripsUIComments) {
        TripsUICommentsList.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        TripsUICommentsList tripsUICommentsList = tripsUIComments.getContent().getTripsUICommentsTabContent().getTripsUICommentsList();
        if (tripsUICommentsList == null || (impressionAnalytics = tripsUICommentsList.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return C86982b.m272981b(clientSideImpressionEventAnalytics, vr0.f205001h);
    }

    /* renamed from: W */
    public static final List<TripsUICommentsList.Comment> m143028W(TripsUIComments tripsUIComments) {
        TripsUICommentsList tripsUICommentsList = tripsUIComments.getContent().getTripsUICommentsTabContent().getTripsUICommentsList();
        List<TripsUICommentsList.Comment> listM116236a = tripsUICommentsList != null ? tripsUICommentsList.m116236a() : null;
        return listM116236a == null ? C41063f.m123527n() : listM116236a;
    }

    /* renamed from: X */
    public static final TripsUIPostCommentSection m143029X(TripsUIComments tripsUIComments) {
        return tripsUIComments.getPostCommentSection().getTripsUIPostCommentSection();
    }

    /* renamed from: Y */
    public static final TripsUITabContentEmpty m143030Y(TripsUIComments tripsUIComments) {
        return tripsUIComments.getContent().getTripsUICommentsTabContent().getTripsUITabContentEmpty();
    }

    /* renamed from: Z */
    public static final TripsUITextAvatar m143031Z(TripsUIComment tripsUIComment) {
        return tripsUIComment.getAvatar().getTripsUIAvatar().getTripsUITextAvatar();
    }

    /* renamed from: a0 */
    public static final List<TripsUIComment> m143033a0(List<TripsUICommentsList.Comment> list) {
        List<TripsUICommentsList.Comment> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUICommentsList.Comment) it.next()).getTripsUIComment());
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* renamed from: s */
    public static final void m143051s(final TripsUIComment tripsUIComment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        C18518c c18518c;
        int i16;
        int i17;
        InterfaceC3048a.Companion companion2;
        int i18;
        ?? r14;
        int i19;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1413043702);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIComment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1413043702, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.comments.CommentItem (TripsCommentsView.kt:225)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1385225870);
            C20475j c20475j = new C20475j();
            int i24 = C20475j.f70343e;
            c20475j.m59707d(interfaceC3048aMo12172C, i24);
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion4, 0.0f, 0.0f, 0.0f, c18518c2.m48144E5(interfaceC3048aMo12172C, i25), 7, null);
            interfaceC3048aMo12172C.mo12271u(-1385220862);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lt2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143052t((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O2), "TripComment");
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1385217406);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIComment) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                Object aVar = new a(tripsUIComment, tracking, c20475j, coroutineScope, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O3 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM144485d = C45869m0.m144485d(modifierM15206a, unit, (Function2) objMo12199O3);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion5.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM144485d);
            InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion6.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion6.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion6.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            TripsUITextAvatar tripsUITextAvatarM143031Z = m143031Z(tripsUIComment);
            interfaceC3048aMo12172C.mo12271u(2002054169);
            if (tripsUITextAvatarM143031Z == null) {
                i18 = i24;
                c18518c = c18518c2;
                i16 = i25;
                i17 = i15;
                companion = companion4;
                r14 = 1;
                companion2 = companion3;
                i19 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier modifierM7352o2 = C1998d1.m7352o(companion4, 0.0f, 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i25), 0.0f, 11, null);
                companion = companion4;
                interfaceC3048aMo12172C.mo12271u(981216196);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion3.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: lt2.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C45284a0.m143053u((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM7352o2, (Function1) objMo12199O4);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion5.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
                Function0<InterfaceC3377c> function0M14357a2 = companion6.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion6.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion6.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion6.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion6.m14362f());
                C2044s c2044s = C2044s.f10280a;
                c18518c = c18518c2;
                i16 = i25;
                i17 = i15;
                companion2 = companion3;
                i18 = i24;
                r14 = 1;
                i19 = 0;
                C18407a.m45697b(new AbstractC75423c.c(tripsUITextAvatarM143031Z.getText()), EnumC75422b.f305394j, null, false, interfaceC3048aMo12172C, 48, 12);
                InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                interfaceC3048a4.mo12244l();
                interfaceC3048a2 = interfaceC3048a4;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, r14, null);
            interfaceC3048a2.mo12271u(2002070146);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new Function1() { // from class: lt2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143054v((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, r14, (Function1) objMo12199O5);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion5.m12808k(), interfaceC3048a2, i19);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, i19);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM241497e);
            Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion5.m12806i(), interfaceC3048a2, 48);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a2, i19);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, companion);
            Function0<InterfaceC3377c> function0M14357a4 = companion6.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion6.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion6.m14362f());
            int i26 = i19;
            C18465v0.m46468a(tripsUIComment.getName(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a2, i16), 0.0f, 11, null), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
            C18465v0.m46468a(tripsUIComment.getTimestamp(), new AbstractC52073a.a(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.a.f208125f << 3, 60);
            m143056x(tripsUIComment, coroutineScope, c20475j, interfaceC3048a2, (i17 & 14) | (i18 << 6));
            interfaceC3048a2.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7426g(), companion5.m12809l(), interfaceC3048a2, i26);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a2, i26);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a2, companion);
            Function0<InterfaceC3377c> function0M14357a5 = companion6.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a5);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7537b3, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion6.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion6.m14362f());
            InterfaceC3048a interfaceC3048a5 = interfaceC3048a2;
            C62940u.m195924b(null, null, false, null, null, 0, new EgdsParagraph(tripsUIComment.getComment(), io0.f193082h), interfaceC3048a5, 0, 63);
            InterfaceC3048a interfaceC3048a6 = interfaceC3048a5;
            interfaceC3048a6.mo12244l();
            interfaceC3048a6.mo12244l();
            interfaceC3048a6.mo12244l();
            interfaceC3048a3 = interfaceC3048a6;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                interfaceC3048a3 = interfaceC3048a6;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lt2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45284a0.m143055w(tripsUIComment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m143052t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m143053u(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m143054v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m143055w(TripsUIComment tripsUIComment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143051s(tripsUIComment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m143056x(final TripsUIComment tripsUIComment, final InterfaceC84103o0 interfaceC84103o0, final C20475j c20475j, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-729642745);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIComment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-729642745, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.comments.CommentItemMenu (TripsCommentsView.kt:295)");
            }
            TripsUIComment.Menu menu = tripsUIComment.getMenu();
            if (menu != null) {
                int i16 = i15 >> 3;
                C53166e.m166823d(interfaceC84103o0, c20475j, menu.getTripsUICommentMenu(), interfaceC3048aMo12172C, (i16 & 112) | (i16 & 14) | (C20475j.f70343e << 3));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lt2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45284a0.m143057y(tripsUIComment, interfaceC84103o0, c20475j, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m143057y(TripsUIComment tripsUIComment, InterfaceC84103o0 interfaceC84103o0, C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143056x(tripsUIComment, interfaceC84103o0, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m143058z(@NotNull final InterfaceC2039q interfaceC2039q, @NotNull final List<TripsUIComment> comments, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
        Intrinsics.checkNotNullParameter(comments, "comments");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1351758984);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(comments) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1351758984, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.comments.CommentList (TripsCommentsView.kt:191)");
            }
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            final List listY0 = CollectionsKt.m123322Y0(comments);
            Boolean boolValueOf = Boolean.valueOf(z14);
            interfaceC3048aMo12172C.mo12271u(-1309104419);
            boolean zMo12268t = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c) | interfaceC3048aMo12172C.mo12203Q(comments);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(z14, lazyListStateM7737c, comments, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, (i15 >> 6) & 14);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(InterfaceC2039q.m7546b(interfaceC2039q, C1998d1.m7352o(C1998d1.m7350m(modifierM7573h, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 1, null), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), 1.0f, false, 2, null), "TripCommentList");
            interfaceC3048aMo12172C.mo12271u(-1309087650);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lt2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143006A((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, false, (Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-1309084787);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listY0);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: lt2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45284a0.m143007B(listY0, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2080b.m7739a(modifierM241497e, lazyListStateM7737c, null, true, null, null, null, false, (Function1) objMo12199O3, interfaceC3048a2, 3072, 244);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lt2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45284a0.m143008C(interfaceC2039q, comments, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
