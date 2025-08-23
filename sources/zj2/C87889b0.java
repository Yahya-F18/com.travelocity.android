package zj2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.AbstractC21841u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyEvent;
import kotlin.PackageSearchVO;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.MultiItemSearchContextInput;
import md0.ak2;
import md0.xx1;
import md0.zl2;
import mj2.C52338n;
import oj2.PackagesError;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p658v0.C76975c;
import p662v4.C77246a;
import p699wb.PackageSearchResultsQuery;
import rz2.C66892f0;
import tj2.C72719a;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import xv3.InterfaceC84103o0;
import zj2.AbstractC87886a;

/* compiled from: PackageSearchListing.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001aª\u0001\u0010\u0015\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00010\u00002#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u000e2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\bH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001al\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00010\u00002!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u009c\u0001\u0010\u001f\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u000e2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00010\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\"\u001aR\u0010#\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b#\u0010$\u001aX\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00010\u00002#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b&\u0010'¨\u0006+²\u0006\u0014\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/t0$e;", "state", "", "isOneKeyActive", "Lsw/a$b;", "oneKeyState", "Lkotlin/Function1;", "Lzj2/a;", "Lkotlin/ParameterName;", "name", "interaction", "", "Lkotlin/Function0;", "onLoading", "Lkotlin/Function2;", "Loj2/i;", "", "onError", "onSuccess", "L", "(Ln0/d3;ZLn0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "result", Defaults.ABLY_VERSION_PARAM, "(Lwb/t0$e;Lkotlin/jvm/functions/Function1;ZLn0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "context", "Lmd0/nd2;", "searchContext", "forceRefresh", "K", "(Lmd0/u40;Lmd0/nd2;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "J", "(Lmd0/u40;ZZLandroidx/compose/runtime/a;I)Ln0/d3;", "E", "(Ln0/d3;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "data", "x", "(Lwb/t0$e;ZLn0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Ldh1/u;", "listItems", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zj2.b0 */
/* loaded from: classes2.dex */
public final class C87889b0 {

    /* compiled from: PackageSearchListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.packages.packageSearch.listing.PackageSearchListingKt$HandleSuccessState$1$1$1", m123675f = "PackageSearchListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zj2.b0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f363796d;

        /* renamed from: e */
        public final /* synthetic */ Function1<PackageSearchResultsQuery.Data, Unit> f363797e;

        /* renamed from: f */
        public final /* synthetic */ PackageSearchResultsQuery.Data f363798f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super PackageSearchResultsQuery.Data, Unit> function1, PackageSearchResultsQuery.Data data, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f363797e = function1;
            this.f363798f = data;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f363797e, this.f363798f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f363796d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f363797e.invoke(this.f363798f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageSearchListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj2.b0$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC21841u> f363799d;

        /* renamed from: e */
        public final /* synthetic */ boolean f363800e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC87886a, Unit> f363801f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends AbstractC21841u> list, boolean z14, Function1<? super AbstractC87886a, Unit> function1) {
            this.f363799d = list;
            this.f363800e = z14;
            this.f363801f = function1;
        }

        /* renamed from: a */
        public final void m276494a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(135964324, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.listing.ListingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackageSearchListing.kt:283)");
            }
            C87893f.m276499e(null, this.f363799d.get(i14), this.f363800e, this.f363801f, interfaceC3048a, AbstractC21841u.f75555e << 3, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m276494a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PackageSearchListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.packages.packageSearch.listing.PackageSearchListingKt$OneKeyLoyaltyMessagingCardState$1$1", m123675f = "PackageSearchListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zj2.b0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f363802d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AndroidOneKeyLoyaltyBannerQuery.Data> f363803e;

        /* renamed from: f */
        public final /* synthetic */ AndroidOneKeyLoyaltyBannerQuery f363804f;

        /* renamed from: g */
        public final /* synthetic */ boolean f363805g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0087n<AndroidOneKeyLoyaltyBannerQuery.Data> interfaceC0087n, AndroidOneKeyLoyaltyBannerQuery androidOneKeyLoyaltyBannerQuery, boolean z14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f363803e = interfaceC0087n;
            this.f363804f = androidOneKeyLoyaltyBannerQuery;
            this.f363805g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f363803e, this.f363804f, this.f363805g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f363802d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f363803e, this.f363804f, null, EnumC76865f.f311916h, this.f363805g, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageSearchListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.packages.packageSearch.listing.PackageSearchListingKt$PackageSearchListing$11$1", m123675f = "PackageSearchListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zj2.b0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f363806d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PackageSearchResultsQuery.Data> f363807e;

        /* renamed from: f */
        public final /* synthetic */ PackageSearchResultsQuery f363808f;

        /* renamed from: g */
        public final /* synthetic */ boolean f363809g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0087n<PackageSearchResultsQuery.Data> interfaceC0087n, PackageSearchResultsQuery packageSearchResultsQuery, boolean z14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f363807e = interfaceC0087n;
            this.f363808f = packageSearchResultsQuery;
            this.f363809g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f363807e, this.f363808f, this.f363809g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f363806d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f363807e, this.f363808f, null, EnumC76865f.f311916h, this.f363809g, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageSearchListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.packages.packageSearch.listing.PackageSearchListingKt$PackageSearchListing$5$1$1", m123675f = "PackageSearchListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zj2.b0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f363810d;

        /* renamed from: e */
        public final /* synthetic */ Function2<PackagesError, Throwable, Unit> f363811e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<PackageSearchResultsQuery.Data> f363812f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function2<? super PackagesError, ? super Throwable, Unit> function2, AbstractC76863d<PackageSearchResultsQuery.Data> abstractC76863d, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f363811e = function2;
            this.f363812f = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f363811e, this.f363812f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th4;
            C23268a.m68194g();
            if (this.f363810d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Function2<PackagesError, Throwable, Unit> function2 = this.f363811e;
            PackageSearchResultsQuery.Data dataMo240752a = this.f363812f.mo240752a();
            PackagesError packagesErrorM229061e = dataMo240752a != null ? C72719a.f293621a.m229061e(dataMo240752a) : null;
            AbstractC76863d<PackageSearchResultsQuery.Data> abstractC76863d = this.f363812f;
            AbstractC76863d.Error error = abstractC76863d instanceof AbstractC76863d.Error ? (AbstractC76863d.Error) abstractC76863d : null;
            if (error == null || (th4 = error.getThrowable()) == null) {
                th4 = new Throwable();
            }
            function2.invoke(packagesErrorM229061e, th4);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageSearchListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.packages.packageSearch.listing.PackageSearchListingKt$PackageSearchListing$5$2$1", m123675f = "PackageSearchListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zj2.b0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f363813d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f363814e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f363814e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f363814e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f363813d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f363814e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final List<AbstractC21841u> m276445A(InterfaceC53426d3<? extends List<? extends AbstractC21841u>> interfaceC53426d3) {
        return (List) interfaceC53426d3.getValue();
    }

    /* renamed from: B */
    public static final Unit m276446B(InterfaceC53426d3 interfaceC53426d3, boolean z14, Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<AbstractC21841u> listM276445A = m276445A(interfaceC53426d3);
        if (listM276445A != null) {
            InterfaceC2252x.m8446e(LazyColumn, listM276445A.size(), new Function1() { // from class: zj2.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C87889b0.m276447C(listM276445A, ((Integer) obj).intValue());
                }
            }, null, C76975c.m241306c(135964324, true, new b(listM276445A, z14, function1)), 4, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Object m276447C(List list, int i14) {
        return "PackagesSearchListingItem$" + ((AbstractC21841u) list.get(i14)).getId();
    }

    /* renamed from: D */
    public static final Unit m276448D(PackageSearchResultsQuery.Data data, boolean z14, InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m276491x(data, z14, interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m276449E(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p604sw.AndroidOneKeyLoyaltyBannerQuery.Data>> r14, boolean r15, kotlin.jvm.functions.Function1<? super zj2.AbstractC87886a, kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zj2.C87889b0.m276449E(n0.d3, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m276450F(AbstractC87886a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m276451G(Function1 function1, String str) {
        OneKeyLoyaltyEvent oneKeyLoyaltyEventM164600a;
        if (str != null && (oneKeyLoyaltyEventM164600a = C52338n.m164600a(str)) != null) {
            function1.invoke(new AbstractC87886a.a(oneKeyLoyaltyEventM164600a));
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m276452H(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        OneKeyLoyaltyEvent oneKeyLoyaltyEventM164600a = C52338n.m164600a(it);
        if (oneKeyLoyaltyEventM164600a != null) {
            function1.invoke(new AbstractC87886a.a(oneKeyLoyaltyEventM164600a));
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m276453I(InterfaceC53426d3 interfaceC53426d3, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m276449E(interfaceC53426d3, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: J */
    public static final InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> m276454J(@NotNull ContextInput context, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(context, "context");
        interfaceC3048a.mo12271u(-1454171053);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1454171053, i14, -1, "com.eg.shareduicomponents.packages.packageSearch.listing.OneKeyLoyaltyMessagingCardState (PackageSearchListing.kt:171)");
        }
        AndroidOneKeyLoyaltyBannerQuery androidOneKeyLoyaltyBannerQuery = new AndroidOneKeyLoyaltyBannerQuery(context, null, zl2.f207722r, xx1.f206409m, AbstractC46506w0.INSTANCE.m146518b(ak2.f187879h), null, null, null, null, 482, null);
        InterfaceC0087n interfaceC0087nM209699x = C66892f0.m209699x(androidOneKeyLoyaltyBannerQuery, null, true, false, interfaceC3048a, 384, 10);
        interfaceC3048a.mo12271u(-789698789);
        if (z15) {
            interfaceC3048a.mo12271u(-789696377);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209699x) | interfaceC3048a.mo12203Q(androidOneKeyLoyaltyBannerQuery) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(interfaceC0087nM209699x, androidOneKeyLoyaltyBannerQuery, z14, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(androidOneKeyLoyaltyBannerQuery, (Function2) objMo12199O, interfaceC3048a, 0);
        }
        interfaceC3048a.mo12262r();
        InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209699x.getState(), null, null, null, interfaceC3048a, 0, 7);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M242495c;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0108  */
    @com.eg.sharedui.NoTestCoverageGenerated
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m276455K(md0.ContextInput r18, @org.jetbrains.annotations.NotNull final md0.MultiItemSearchContextInput r19, boolean r20, final boolean r21, kotlin.jvm.functions.Function1<? super zj2.AbstractC87886a, kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function2<? super oj2.PackagesError, ? super java.lang.Throwable, kotlin.Unit> r24, kotlin.jvm.functions.Function1<? super p699wb.PackageSearchResultsQuery.Data, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zj2.C87889b0.m276455K(md0.u40, md0.nd2, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    @com.eg.sharedui.NoTestCoverageGenerated
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m276456L(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.PackageSearchResultsQuery.Data>> r29, boolean r30, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p604sw.AndroidOneKeyLoyaltyBannerQuery.Data>> r31, kotlin.jvm.functions.Function1<? super zj2.AbstractC87886a, kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function2<? super oj2.PackagesError, ? super java.lang.Throwable, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super p699wb.PackageSearchResultsQuery.Data, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zj2.C87889b0.m276456L(n0.d3, boolean, n0.d3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m276457M(AbstractC87886a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final InterfaceC53449i1 m276458N() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* renamed from: O */
    public static final Unit m276459O(InterfaceC53426d3 interfaceC53426d3, boolean z14, InterfaceC53426d3 interfaceC53426d32, Function1 function1, Function0 function0, Function2 function2, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m276456L(interfaceC53426d3, z14, interfaceC53426d32, function1, function0, function2, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m276460P(AbstractC87886a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m276461Q() {
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m276462R(PackagesError packagesError, Throwable th4) {
        Intrinsics.checkNotNullParameter(th4, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m276463S(PackageSearchResultsQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m276464T(ContextInput contextInput, MultiItemSearchContextInput multiItemSearchContextInput, boolean z14, boolean z15, Function1 function1, Function0 function0, Function2 function2, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m276455K(contextInput, multiItemSearchContextInput, z14, z15, function1, function0, function2, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m276465U() {
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m276466V(PackagesError packagesError, Throwable th4) {
        Intrinsics.checkNotNullParameter(th4, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m276467W(PackageSearchResultsQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m276489v(PackageSearchResultsQuery.Data data, @NotNull final Function1<? super PackageSearchResultsQuery.Data, Unit> onSuccess, boolean z14, @NotNull InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState, @NotNull Function1<? super AbstractC87886a, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PackageSearchResultsQuery.Data data2;
        final boolean z15;
        final InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3;
        final Function1<? super AbstractC87886a, Unit> function1;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(oneKeyState, "oneKeyState");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(23098480);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSuccess) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(oneKeyState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            data2 = data;
            function1 = interaction;
            interfaceC53426d3 = oneKeyState;
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(23098480, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.listing.HandleSuccessState (PackageSearchListing.kt:114)");
            }
            if (data == null) {
                data2 = data;
                function1 = interaction;
                interfaceC53426d3 = oneKeyState;
                z15 = z14;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1893714003);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(data);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(onSuccess, data, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(data, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                data2 = data;
                m276491x(data2, z14, oneKeyState, interaction, interfaceC3048aMo12172C, (i15 >> 3) & 8176, 0);
                z15 = z14;
                interfaceC53426d3 = oneKeyState;
                function1 = interaction;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final PackageSearchResultsQuery.Data data3 = data2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zj2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87889b0.m276490w(data3, onSuccess, z15, interfaceC53426d3, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m276490w(PackageSearchResultsQuery.Data data, Function1 function1, boolean z14, InterfaceC53426d3 interfaceC53426d3, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m276489v(data, function1, z14, interfaceC53426d3, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
    @com.eg.sharedui.NoTestCoverageGenerated
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m276491x(@org.jetbrains.annotations.NotNull final p699wb.PackageSearchResultsQuery.Data r23, final boolean r24, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p604sw.AndroidOneKeyLoyaltyBannerQuery.Data>> r25, kotlin.jvm.functions.Function1<? super zj2.AbstractC87886a, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zj2.C87889b0.m276491x(wb.t0$e, boolean, n0.d3, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m276492y(AbstractC87886a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final List m276493z(PackageSearchVO packageSearchVO) {
        if (packageSearchVO != null) {
            return packageSearchVO.m64149b();
        }
        return null;
    }
}
