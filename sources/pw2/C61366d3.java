package pw2;

import a03.C0083j;
import a03.InterfaceC0087n;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw2.C5586z1;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import ev2.C25776b;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ma.AbstractC46506w0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import s90.SharedUIAndroid_TripItineraryQuery;
import tv2.AbstractC74249l0;
import tv2.AbstractC74267u0;
import tv2.C74231c0;
import tv2.C74238g;
import tv2.C74240h;
import tv2.C74264t;
import tv2.C74266u;
import tv2.C74268v;
import tv2.C74270w;
import tv2.C74273y;
import tv2.EnumC74261r0;
import tv2.InterfaceC74271w0;
import u90.RemoveItineraryItem;
import u90.TripsUIItineraryBuilderHeadingCard;
import u90.TripsUIItineraryLoadingResponse;
import u90.TripsUIItinerarySection;
import u90.TripsUIItinerarySuccessResponse;
import uv2.InterfaceC76627a;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import vq1.C78237t;
import vu2.InterfaceC78415a;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripItineraryView.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a9\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0099\u0001\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0083\u0001\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00062\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00180\u001fH\u0007¢\u0006\u0004\b\"\u0010#\u001aU\u0010,\u001a\u00020\u00182\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0%2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b,\u0010-\u001a?\u00105\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u00020.2\u0012\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f01002\u0006\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u000203H\u0001¢\u0006\u0004\b5\u00106\u001a\u0017\u00108\u001a\u00020\u00182\u0006\u00107\u001a\u000203H\u0003¢\u0006\u0004\b8\u00109\u001a=\u0010=\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u00062\u001c\u00104\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030<0\u0004\u0012\u0004\u0012\u00020\u00180\u001fH\u0003¢\u0006\u0004\b=\u0010>\u001a=\u0010?\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b?\u0010@\"\u001a\u0010D\u001a\u0004\u0018\u00010A*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C\"\u001e\u0010H\u001a\b\u0012\u0004\u0012\u00020E0\u0004*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006L²\u0006\u0016\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0016\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010J\u001a\b\u0012\u0004\u0012\u0002030\u00178\nX\u008a\u0084\u0002²\u0006\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000f018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "", "tripId", "", C20314k.a.f69535g, "", "isRecommendationsEnabled", "Ls90/a;", "P", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;Z)Ls90/a;", "viewModelKey", "Lvz2/e;", "batching", "La03/n;", "Ls90/a$b;", "Q", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "launchedEffectKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lkotlin/Function0;", "", "onComplete", "onStart", "onError", "s", "(Lmd0/u40;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "tripItineraryPreferencesSet", "Lkotlin/Function1;", "Lwt2/c;", "navAction", "y", "(Lmd0/u40;Ljava/lang/String;ZLjava/util/List;ZLjava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "sharedUIViewModel", "Luz2/d$c;", "result", "Lxv3/o0;", "scope", "query", "Landroid/os/Handler;", "handler", "R", "(La03/n;Luz2/d$c;Lxv3/o0;Ls90/a;Lwz2/a;Luz2/f;Landroid/os/Handler;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "state", "Liz2/c;", "forceRefresh", "x", "(Landroidx/compose/ui/Modifier;Ln0/d3;ZLiz2/c;Landroidx/compose/runtime/a;II)V", "refreshDataAction", "n", "(Liz2/c;Landroidx/compose/runtime/a;I)V", "data", "preferencesSet", "Ltv2/l0;", "q", "(Ls90/a$b;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "L", "(Ljava/lang/String;Ljava/lang/Boolean;Lwz2/a;Luz2/f;Lvz2/e;)V", "Lu90/h1;", "N", "(Ls90/a$b;)Lu90/h1;", "card", "Lu90/x5;", "O", "(Ls90/a$b;)Ljava/util/List;", "sections", "currentTags", "currentOnRefresh", "rememberedState", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.d3 */
/* loaded from: classes2.dex */
public final class C61366d3 {

    /* compiled from: TripItineraryView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryViewKt$TripItineraryData$2$1", m123675f = "TripItineraryView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw2.d3$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244069d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> f244070e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripItineraryQuery f244071f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f244072g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f244073h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> interfaceC0087n, SharedUIAndroid_TripItineraryQuery c68087a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f244070e = interfaceC0087n;
            this.f244071f = c68087a;
            this.f244072g = enumC81214a;
            this.f244073h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f244070e, this.f244071f, this.f244072g, this.f244073h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244069d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f244070e.mo241L2(this.f244071f, this.f244072g, this.f244073h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripItineraryView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryViewKt$TripItineraryView$2$1", m123675f = "TripItineraryView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw2.d3$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244074d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76627a f244075e;

        /* renamed from: f */
        public final /* synthetic */ Context f244076f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC76627a interfaceC76627a, Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f244075e = interfaceC76627a;
            this.f244076f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f244075e, this.f244076f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244074d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f244075e.showSurvey(this.f244076f, Constants.SURVEY_INTERCEPT_ID_ITIN);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripItineraryView.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"pw2/d3$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.d3$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> f244077a;

        /* renamed from: b */
        public final /* synthetic */ SharedUIAndroid_TripItineraryQuery f244078b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f244079c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f244080d;

        public c(InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> interfaceC0087n, SharedUIAndroid_TripItineraryQuery c68087a, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f244077a = interfaceC0087n;
            this.f244078b = c68087a;
            this.f244079c = enumC81214a;
            this.f244080d = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f244077a.mo241L2(this.f244078b, this.f244079c, fetchStrategy, true);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f244077a.mo241L2(this.f244078b, this.f244079c, this.f244080d, true);
        }
    }

    /* compiled from: TripItineraryView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryViewKt$pollRefresh$1$1", m123675f = "TripItineraryView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw2.d3$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244081d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> f244082e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripItineraryQuery f244083f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f244084g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f244085h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> interfaceC0087n, SharedUIAndroid_TripItineraryQuery c68087a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f244082e = interfaceC0087n;
            this.f244083f = c68087a;
            this.f244084g = enumC81214a;
            this.f244085h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f244082e, this.f244083f, this.f244084g, this.f244085h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244081d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f244082e.mo241L2(this.f244083f, this.f244084g, this.f244085h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m191760A(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: B */
    public static final Unit m191761B(InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C74231c0.Payload aVarM233947a = ((C74231c0) it).getPayload();
        m191760A(interfaceC53449i1, aVarM233947a != null ? aVarM233947a.m233949a() : null);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m191762C(ContextInput u40Var, String str, boolean z14, List list, boolean z15, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191804y(u40Var, str, z14, list, z15, str2, enumC81214a, enumC76865f, abstractC78634e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Function0<InterfaceC35841c> m191764E(InterfaceC53426d3<? extends Function0<? extends InterfaceC35841c>> interfaceC53426d3) {
        return (Function0) interfaceC53426d3.getValue();
    }

    /* renamed from: F */
    public static final AbstractC76863d<SharedUIAndroid_TripItineraryQuery.Data> m191765F(InterfaceC53449i1<AbstractC76863d<SharedUIAndroid_TripItineraryQuery.Data>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: G */
    public static final void m191766G(InterfaceC53449i1<AbstractC76863d<SharedUIAndroid_TripItineraryQuery.Data>> interfaceC53449i1, AbstractC76863d<SharedUIAndroid_TripItineraryQuery.Data> abstractC76863d) {
        interfaceC53449i1.setValue(abstractC76863d);
    }

    /* renamed from: H */
    public static final Unit m191767H(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m191768I(InterfaceC53426d3 interfaceC53426d3, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m191764E(interfaceC53426d3).invoke();
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m191769J(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, boolean z14, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191803x(modifier, interfaceC53426d3, z14, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m191770K(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m191771L(@NotNull String tripId, Boolean bool, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripItineraryQuery(C66892f0.m209689n().contextInput(), tripId, AbstractC46506w0.INSTANCE.m146519c(bool), null, 8, null), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: M */
    public static /* synthetic */ void m191772M(String str, Boolean bool, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 8) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 16) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m191771L(str, bool, enumC81214a, enumC76865f, abstractC78634e);
    }

    /* renamed from: N */
    public static final TripsUIItineraryBuilderHeadingCard m191773N(SharedUIAndroid_TripItineraryQuery.Data bVar) {
        TripsUIItineraryLoadingResponse.Card aVarM235588a;
        TripsUIItinerarySuccessResponse.Card aVarM235455a;
        TripsUIItineraryBuilderHeadingCard c75147h1M235457a;
        TripsUIItinerarySuccessResponse c75112c6M191756t = C61364d1.m191756t(bVar);
        if (c75112c6M191756t != null && (aVarM235455a = c75112c6M191756t.getCard()) != null && (c75147h1M235457a = aVarM235455a.getTripsUIItineraryBuilderHeadingCard()) != null) {
            return c75147h1M235457a;
        }
        TripsUIItineraryLoadingResponse c75151h5M191755s = C61364d1.m191755s(bVar);
        if (c75151h5M191755s == null || (aVarM235588a = c75151h5M191755s.getCard()) == null) {
            return null;
        }
        return aVarM235588a.getTripsUIItineraryBuilderHeadingCard();
    }

    /* renamed from: O */
    public static final List<TripsUIItinerarySection> m191774O(SharedUIAndroid_TripItineraryQuery.Data bVar) {
        ArrayList arrayList;
        List<TripsUIItineraryLoadingResponse.Section> listM235590c;
        List<TripsUIItinerarySuccessResponse.Section> listM235456b;
        TripsUIItinerarySuccessResponse c75112c6M191756t = C61364d1.m191756t(bVar);
        if (c75112c6M191756t != null && (listM235456b = c75112c6M191756t.m235456b()) != null) {
            List<TripsUIItinerarySuccessResponse.Section> list = listM235456b;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((TripsUIItinerarySuccessResponse.Section) it.next()).getTripsUIItinerarySection());
            }
            return arrayList2;
        }
        TripsUIItineraryLoadingResponse c75151h5M191755s = C61364d1.m191755s(bVar);
        if (c75151h5M191755s == null || (listM235590c = c75151h5M191755s.m235590c()) == null) {
            arrayList = null;
        } else {
            List<TripsUIItineraryLoadingResponse.Section> list2 = listM235590c;
            arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList.add(((TripsUIItineraryLoadingResponse.Section) it4.next()).getTripsUIItinerarySection());
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: P */
    public static final SharedUIAndroid_TripItineraryQuery m191775P(ContextInput u40Var, String str, List<String> list, boolean z14) {
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        return new SharedUIAndroid_TripItineraryQuery(u40Var, str, bVar.m146518b(Boolean.valueOf(z14)), bVar.m146519c(list));
    }

    /* renamed from: Q */
    public static final InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> m191776Q(String str, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1956662445);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1956662445, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.getTripItinerarySharedUIModel (TripItineraryView.kt:83)");
        }
        InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, str, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* renamed from: R */
    public static final void m191777R(@NotNull final InterfaceC0087n<SharedUIAndroid_TripItineraryQuery.Data> sharedUIViewModel, @NotNull AbstractC76863d.Success<SharedUIAndroid_TripItineraryQuery.Data> result, @NotNull final InterfaceC84103o0 scope, @NotNull final SharedUIAndroid_TripItineraryQuery query, @NotNull final EnumC81214a cacheStrategy, @NotNull final EnumC76865f fetchStrategy, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(sharedUIViewModel, "sharedUIViewModel");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(handler, "handler");
        TripsUIItineraryLoadingResponse c75151h5M191755s = C61364d1.m191755s(result.mo240752a());
        if ((c75151h5M191755s != null ? Integer.valueOf(c75151h5M191755s.getPollingInterval()) : null) != null) {
            handler.postDelayed(new Runnable() { // from class: pw2.y2
                @Override // java.lang.Runnable
                public final void run() {
                    C61366d3.m191779T(scope, sharedUIViewModel, query, cacheStrategy, fetchStrategy);
                }
            }, r7.intValue());
        }
    }

    /* renamed from: S */
    public static /* synthetic */ void m191778S(InterfaceC0087n interfaceC0087n, AbstractC76863d.Success cVar, InterfaceC84103o0 interfaceC84103o0, SharedUIAndroid_TripItineraryQuery c68087a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Handler handler, int i14, Object obj) {
        if ((i14 & 64) != 0) {
            handler = new Handler(Looper.getMainLooper());
        }
        m191777R(interfaceC0087n, cVar, interfaceC84103o0, c68087a, enumC81214a, enumC76865f, handler);
    }

    /* renamed from: T */
    public static final void m191779T(InterfaceC84103o0 interfaceC84103o0, InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripItineraryQuery c68087a, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        C84086k.m264625d(interfaceC84103o0, null, null, new d(interfaceC0087n, c68087a, enumC81214a, enumC76865f, null), 3, null);
    }

    /* renamed from: n */
    public static final void m191793n(final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(303890250);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(303890250, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.SignalHandler (TripItineraryView.kt:287)");
            }
            C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048aMo12172C, 0);
            int i16 = C0083j.f360e;
            final Function1<RefreshRemoveItineraryItemInput, InterfaceC78415a> function1M191834h = C61397i.m191834h(null, c0083jM209696u, interfaceC3048aMo12172C, i16 << 3, 1);
            final Function1<AbstractC74267u0, InterfaceC78415a> function1M76525j = C25776b.m76525j(null, c0083jM209696u, interfaceC3048aMo12172C, i16 << 3, 1);
            KClass[] kClassArr = {Reflection.m123839c(C74270w.class), Reflection.m123839c(C74268v.class), Reflection.m123839c(C74264t.class), Reflection.m123839c(C74266u.class), Reflection.m123839c(C74240h.class)};
            interfaceC3048aMo12172C.mo12271u(-1619341768);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) | interfaceC3048aMo12172C.mo12268t(function1M191834h) | interfaceC3048aMo12172C.mo12268t(function1M76525j);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.r2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61366d3.m191794o(interfaceC35841c, function1M191834h, function1M76525j, (AbstractC74249l0) obj);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.s2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61366d3.m191795p(interfaceC35841c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public static final Unit m191794o(InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74273y) {
            C74273y c74273y = (C74273y) signal;
            if (c74273y.getTopic() == EnumC74261r0.f300094t && (c74273y.getPayload() instanceof InterfaceC74271w0.a)) {
                interfaceC35841c.invoke();
            }
        } else if ((signal instanceof C74268v) || (signal instanceof C74270w)) {
            interfaceC35841c.invoke();
        } else {
            RemoveItineraryItem.Primer cVar = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (signal instanceof C74264t) {
                ((InterfaceC78415a) function1.invoke(new RefreshRemoveItineraryItemInput(((C74264t) signal).getPayload(), cVar, 2, objArr3 == true ? 1 : 0))).execute();
            } else if (signal instanceof C74266u) {
                ((InterfaceC78415a) function1.invoke(new RefreshRemoveItineraryItemInput(objArr2 == true ? 1 : 0, ((C74266u) signal).getPayload(), 1, objArr == true ? 1 : 0))).execute();
            } else if (signal instanceof C74240h) {
                ((InterfaceC78415a) function12.invoke(((C74240h) signal).getPayload())).execute();
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m191795p(InterfaceC35841c interfaceC35841c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191793n(interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m191796q(final SharedUIAndroid_TripItineraryQuery.Data bVar, final boolean z14, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function12 = function1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1326278638);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bVar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1326278638, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItinerary (TripItineraryView.kt:342)");
            }
            if (bVar.getTripItinerary().getTripsUIItemsEmptyState() != null) {
                interfaceC3048aMo12172C.mo12271u(437193978);
                Modifier modifierM245749c = C78237t.m245749c(Modifier.INSTANCE);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM245749c, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C5586z1.m25568f(bVar.getTripItinerary().getTripsUIItemsEmptyState(), null, interfaceC3048aMo12172C, 0, 2);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else if (C61364d1.m191754r(bVar) != null) {
                interfaceC3048aMo12172C.mo12271u(437541209);
                C61436n3.m191968i(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), false, C61364d1.m191754r(bVar), null, function12, interfaceC3048aMo12172C, ((i15 << 6) & 57344) | 54, 8);
                interfaceC3048aMo12172C.mo12262r();
                function12 = function1;
            } else {
                interfaceC3048aMo12172C.mo12271u(437811343);
                int i17 = i15;
                function12 = function1;
                C61431m5.m191944p(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), m191773N(bVar), m191774O(bVar), function12, z14, interfaceC3048aMo12172C, ((i17 << 3) & 7168) | 6 | ((i17 << 9) & 57344), 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.t2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61366d3.m191797r(bVar, z14, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m191797r(SharedUIAndroid_TripItineraryQuery.Data bVar, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191796q(bVar, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191798s(md0.ContextInput r37, @org.jetbrains.annotations.NotNull final java.lang.String r38, boolean r39, java.util.List<java.lang.String> r40, java.lang.String r41, java.lang.String r42, wz2.EnumC81214a r43, uz2.EnumC76865f r44, vz2.AbstractC78634e r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61366d3.m191798s(md0.u40, java.lang.String, boolean, java.util.List, java.lang.String, java.lang.String, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: t */
    public static final List<String> m191799t(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: u */
    public static final void m191800u(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: v */
    public static final Unit m191801v(InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripItineraryQuery c68087a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74231c0) {
            C74231c0.Payload aVarM233947a = ((C74231c0) signal).getPayload();
            m191800u(interfaceC53449i1, aVarM233947a != null ? aVarM233947a.m233949a() : null);
        } else {
            interfaceC0087n.mo241L2(c68087a, enumC81214a, enumC76865f, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m191802w(ContextInput u40Var, String str, boolean z14, List list, String str2, String str3, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m191798s(u40Var, str, z14, list, str2, str3, enumC81214a, enumC76865f, abstractC78634e, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dd  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191803x(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<s90.SharedUIAndroid_TripItineraryQuery.Data>> r22, final boolean r23, iz2.InterfaceC35841c r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61366d3.m191803x(androidx.compose.ui.Modifier, n0.d3, boolean, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010e  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191804y(md0.ContextInput r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, final boolean r26, java.util.List<java.lang.String> r27, boolean r28, java.lang.String r29, wz2.EnumC81214a r30, uz2.EnumC76865f r31, vz2.AbstractC78634e r32, kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61366d3.m191804y(md0.u40, java.lang.String, boolean, java.util.List, boolean, java.lang.String, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final List<String> m191805z(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: D */
    public static final InterfaceC35841c m191763D(InterfaceC35841c interfaceC35841c) {
        return interfaceC35841c;
    }
}
