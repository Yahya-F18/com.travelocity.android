package as3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import bs3.InstallReferrerResult;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.miui.referrer.api.GetAppsReferrerClient;
import com.miui.referrer.api.GetAppsReferrerStateListener;
import ds3.C23112e;
import du3.C23268a;
import io.branch.referral.C35121b0;
import io.branch.referral.C35134i;
import io.branch.referral.EnumC35159v;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p385io.CloseableKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84137w2;
import xv3.C84146z;
import xv3.InterfaceC84103o0;
import xv3.InterfaceC84138x;

/* compiled from: InstallReferrers.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m122960d2 = {"Landroid/content/Context;", "context", "Lbs3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "g", "h", PhoneLaunchActivity.TAG, "", "fbAppId", "j", "(Landroid/content/Context;Ljava/lang/String;)Lbs3/a;", "provider", "k", "b", "", "allReferrers", "e", "(Ljava/util/List;)Lbs3/a;", "latestReferrer", "i", "(Ljava/util/List;Lbs3/a;)Lbs3/a;", "Branch-SDK_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: as3.c */
/* loaded from: classes11.dex */
public final class C5382c {

    /* compiled from: InstallReferrers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2", m123675f = "InstallReferrers.kt", m123676l = {345, 345, 345, 345, 345}, m123677m = "invokeSuspend")
    /* renamed from: as3.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

        /* renamed from: d */
        public Object f29076d;

        /* renamed from: e */
        public Object f29077e;

        /* renamed from: f */
        public Object f29078f;

        /* renamed from: g */
        public Object f29079g;

        /* renamed from: h */
        public Object f29080h;

        /* renamed from: i */
        public int f29081i;

        /* renamed from: j */
        public int f29082j;

        /* renamed from: k */
        public /* synthetic */ Object f29083k;

        /* renamed from: l */
        public final /* synthetic */ Context f29084l;

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
        @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$googleReferrer$1", m123675f = "InstallReferrers.kt", m123676l = {339}, m123677m = "invokeSuspend")
        /* renamed from: as3.c$a$a, reason: collision with other inner class name */
        public static final class C89286a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

            /* renamed from: d */
            public int f29085d;

            /* renamed from: e */
            public final /* synthetic */ Context f29086e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89286a(Context context, Continuation<? super C89286a> continuation) {
                super(2, continuation);
                this.f29086e = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89286a(this.f29086e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29085d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                Context context = this.f29086e;
                this.f29085d = 1;
                Object objM25065c = C5382c.m25065c(context, this);
                return objM25065c == objM68194g ? objM68194g : objM25065c;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
                return ((C89286a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
        @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$huaweiReferrer$1", m123675f = "InstallReferrers.kt", m123676l = {340}, m123677m = "invokeSuspend")
        /* renamed from: as3.c$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

            /* renamed from: d */
            public int f29087d;

            /* renamed from: e */
            public final /* synthetic */ Context f29088e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f29088e = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f29088e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29087d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                Context context = this.f29088e;
                this.f29087d = 1;
                Object objM25066d = C5382c.m25066d(context, this);
                return objM25066d == objM68194g ? objM68194g : objM25066d;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
        @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$metaReferrer$1", m123675f = "InstallReferrers.kt", m123676l = {343}, m123677m = "invokeSuspend")
        /* renamed from: as3.c$a$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

            /* renamed from: d */
            public int f29089d;

            /* renamed from: e */
            public final /* synthetic */ Context f29090e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Context context, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f29090e = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new c(this.f29090e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29089d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                Context context = this.f29090e;
                this.f29089d = 1;
                Object objM25068f = C5382c.m25068f(context, this);
                return objM25068f == objM68194g ? objM68194g : objM25068f;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
                return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
        @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$samsungReferrer$1", m123675f = "InstallReferrers.kt", m123676l = {341}, m123677m = "invokeSuspend")
        /* renamed from: as3.c$a$d */
        public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

            /* renamed from: d */
            public int f29091d;

            /* renamed from: e */
            public final /* synthetic */ Context f29092e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Context context, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f29092e = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new d(this.f29092e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29091d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                Context context = this.f29092e;
                this.f29091d = 1;
                Object objM25069g = C5382c.m25069g(context, this);
                return objM25069g == objM68194g ? objM68194g : objM25069g;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
                return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
        @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$xiaomiReferrer$1", m123675f = "InstallReferrers.kt", m123676l = {342}, m123677m = "invokeSuspend")
        /* renamed from: as3.c$a$e */
        public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

            /* renamed from: d */
            public int f29093d;

            /* renamed from: e */
            public final /* synthetic */ Context f29094e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Context context, Continuation<? super e> continuation) {
                super(2, continuation);
                this.f29094e = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new e(this.f29094e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29093d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                Context context = this.f29094e;
                this.f29093d = 1;
                Object objM25070h = C5382c.m25070h(context, this);
                return objM25070h == objM68194g ? objM68194g : objM25070h;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
                return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29084l = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f29084l, continuation);
            aVar.f29083k = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x015a  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0175  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x018d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 451
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: as3.C5382c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InstallReferrers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$getGooglePlayStoreReferrerDetails$2", m123675f = "InstallReferrers.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
    /* renamed from: as3.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

        /* renamed from: d */
        public int f29095d;

        /* renamed from: e */
        public final /* synthetic */ Context f29096e;

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"as3/c$b$a", "Lcom/android/installreferrer/api/InstallReferrerStateListener;", "", "responseInt", "", "onInstallReferrerSetupFinished", "(I)V", "onInstallReferrerServiceDisconnected", "()V", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: as3.c$b$a */
        public static final class a implements InstallReferrerStateListener {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC84138x<InstallReferrerResult> f29097a;

            /* renamed from: b */
            public final /* synthetic */ InstallReferrerClient f29098b;

            public a(InterfaceC84138x<InstallReferrerResult> interfaceC84138x, InstallReferrerClient installReferrerClient) {
                this.f29097a = interfaceC84138x;
                this.f29098b = installReferrerClient;
            }

            @Override // com.android.installreferrer.api.InstallReferrerStateListener
            public void onInstallReferrerServiceDisconnected() {
                if (this.f29097a.mo264437r()) {
                    return;
                }
                this.f29097a.mo264754A(null);
            }

            @Override // com.android.installreferrer.api.InstallReferrerStateListener
            public void onInstallReferrerSetupFinished(int responseInt) {
                C35134i.m105077m("Caught getGooglePlayStoreReferrerDetails onInstallReferrerSetupFinished response code: " + responseInt);
                InstallReferrerResult installReferrerResult = null;
                if (responseInt == 0) {
                    InterfaceC84138x<InstallReferrerResult> interfaceC84138x = this.f29097a;
                    try {
                        ReferrerDetails installReferrer = this.f29098b.getInstallReferrer();
                        installReferrerResult = new InstallReferrerResult(EnumC35159v.Google_Play_Store.m105251b(), installReferrer.getInstallBeginTimestampSeconds(), installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), false, 16, null);
                    } catch (Exception e14) {
                        C35134i.m105077m("Caught getGooglePlayStoreReferrerDetails installReferrer exception: " + e14);
                    }
                    interfaceC84138x.mo264754A(installReferrerResult);
                } else {
                    this.f29097a.mo264754A(null);
                }
                this.f29098b.endConnection();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f29096e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f29096e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f29095d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC84138x interfaceC84138xM264773b = C84146z.m264773b(null, 1, null);
                    InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this.f29096e.getApplicationContext()).build();
                    installReferrerClientBuild.startConnection(new a(interfaceC84138xM264773b, installReferrerClientBuild));
                    this.f29095d = 1;
                    obj = interfaceC84138xM264773b.mo264749l(this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e14) {
                C35134i.m105077m("Caught getGooglePlayStoreReferrerDetails exception: " + e14);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InstallReferrers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$getHuaweiAppGalleryReferrerDetails$2", m123675f = "InstallReferrers.kt", m123676l = {118}, m123677m = "invokeSuspend")
    /* renamed from: as3.c$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

        /* renamed from: d */
        public int f29099d;

        /* renamed from: e */
        public final /* synthetic */ Context f29100e;

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"as3/c$c$a", "Lcom/huawei/hms/ads/installreferrer/api/InstallReferrerStateListener;", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: as3.c$c$a */
        public static final class a implements com.huawei.hms.ads.installreferrer.api.InstallReferrerStateListener {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC84138x<InstallReferrerResult> f29101a;

            /* renamed from: b */
            public final /* synthetic */ com.huawei.hms.ads.installreferrer.api.InstallReferrerClient f29102b;

            public a(InterfaceC84138x<InstallReferrerResult> interfaceC84138x, com.huawei.hms.ads.installreferrer.api.InstallReferrerClient installReferrerClient) {
                this.f29101a = interfaceC84138x;
                this.f29102b = installReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f29100e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f29100e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f29099d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (!C23112e.m67671a("com.huawei.hms.ads.installreferrer.api.InstallReferrerClient")) {
                        return null;
                    }
                    InterfaceC84138x interfaceC84138xM264773b = C84146z.m264773b(null, 1, null);
                    com.huawei.hms.ads.installreferrer.api.InstallReferrerClient installReferrerClientBuild = com.huawei.hms.ads.installreferrer.api.InstallReferrerClient.newBuilder(this.f29100e).build();
                    installReferrerClientBuild.startConnection(new a(interfaceC84138xM264773b, installReferrerClientBuild));
                    this.f29099d = 1;
                    obj = interfaceC84138xM264773b.mo264749l(this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e14) {
                C35134i.m105077m("Caught getHuaweiAppGalleryReferrerDetails exception: " + e14);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InstallReferrers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$getMetaInstallReferrerDetails$2", m123675f = "InstallReferrers.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: as3.c$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

        /* renamed from: d */
        public int f29103d;

        /* renamed from: e */
        public final /* synthetic */ Context f29104e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f29104e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f29104e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f29103d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                String fbAppID = C35121b0.f133671k;
                if (fbAppID != null && fbAppID.length() != 0) {
                    Context context = this.f29104e;
                    Intrinsics.checkNotNullExpressionValue(fbAppID, "fbAppID");
                    return C5382c.m25072j(context, fbAppID);
                }
                C35134i.m105067a("No Facebook App ID provided. Can't check for Meta Install Referrer");
                return null;
            } catch (Exception e14) {
                C35134i.m105068b("Exception in getMetaInstallReferrerDetails: " + e14);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InstallReferrers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$getSamsungGalaxyStoreReferrerDetails$2", m123675f = "InstallReferrers.kt", m123676l = {175}, m123677m = "invokeSuspend")
    /* renamed from: as3.c$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

        /* renamed from: d */
        public int f29105d;

        /* renamed from: e */
        public final /* synthetic */ Context f29106e;

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"as3/c$e$a", "Lcom/samsung/android/sdk/sinstallreferrer/api/InstallReferrerStateListener;", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: as3.c$e$a */
        public static final class a implements com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerStateListener {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC84138x<InstallReferrerResult> f29107a;

            /* renamed from: b */
            public final /* synthetic */ com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient f29108b;

            public a(InterfaceC84138x<InstallReferrerResult> interfaceC84138x, com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient installReferrerClient) {
                this.f29107a = interfaceC84138x;
                this.f29108b = installReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f29106e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(this.f29106e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f29105d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (!C23112e.m67671a("com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient")) {
                        return null;
                    }
                    InterfaceC84138x interfaceC84138xM264773b = C84146z.m264773b(null, 1, null);
                    com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient installReferrerClientBuild = com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient.newBuilder(this.f29106e).build();
                    installReferrerClientBuild.startConnection(new a(interfaceC84138xM264773b, installReferrerClientBuild));
                    this.f29105d = 1;
                    obj = interfaceC84138xM264773b.mo264749l(this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e14) {
                C35134i.m105077m("Caught getSamsungGalaxyStoreReferrerDetails exception: " + e14);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InstallReferrers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lbs3/a;", "<anonymous>", "(Lxv3/o0;)Lbs3/a;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.InstallReferrersKt$getXiaomiGetAppsReferrerDetails$2", m123675f = "InstallReferrers.kt", m123676l = {226}, m123677m = "invokeSuspend")
    /* renamed from: as3.c$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InstallReferrerResult>, Object> {

        /* renamed from: d */
        public int f29109d;

        /* renamed from: e */
        public final /* synthetic */ Context f29110e;

        /* compiled from: InstallReferrers.kt */
        @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"as3/c$f$a", "Lcom/miui/referrer/api/GetAppsReferrerStateListener;", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: as3.c$f$a */
        public static final class a implements GetAppsReferrerStateListener {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC84138x<InstallReferrerResult> f29111a;

            /* renamed from: b */
            public final /* synthetic */ GetAppsReferrerClient f29112b;

            public a(InterfaceC84138x<InstallReferrerResult> interfaceC84138x, GetAppsReferrerClient getAppsReferrerClient) {
                this.f29111a = interfaceC84138x;
                this.f29112b = getAppsReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f29110e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new f(this.f29110e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f29109d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (!C23112e.m67671a("com.miui.referrer.api.GetAppsReferrerClient")) {
                        return null;
                    }
                    InterfaceC84138x interfaceC84138xM264773b = C84146z.m264773b(null, 1, null);
                    GetAppsReferrerClient getAppsReferrerClientBuild = GetAppsReferrerClient.Companion.newBuilder(this.f29110e).build();
                    getAppsReferrerClientBuild.startConnection(new a(interfaceC84138xM264773b, getAppsReferrerClientBuild));
                    this.f29109d = 1;
                    obj = interfaceC84138xM264773b.mo264749l(this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e14) {
                C35134i.m105077m("Caught getXiaomiGetAppsReferrerDetails exception: " + e14);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InstallReferrerResult> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final Object m25064b(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return C84137w2.m264753c(new a(context, null), continuation);
    }

    /* renamed from: c */
    public static final Object m25065c(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new b(context, null), continuation);
    }

    /* renamed from: d */
    public static final Object m25066d(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new c(context, null), continuation);
    }

    /* renamed from: e */
    public static final InstallReferrerResult m25067e(@NotNull List<InstallReferrerResult> allReferrers) {
        Object obj;
        Intrinsics.checkNotNullParameter(allReferrers, "allReferrers");
        List<InstallReferrerResult> list = allReferrers;
        Iterator it = CollectionsKt.m123355s0(list).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long latestInstallTimestamp = ((InstallReferrerResult) next).getLatestInstallTimestamp();
                do {
                    Object next2 = it.next();
                    long latestInstallTimestamp2 = ((InstallReferrerResult) next2).getLatestInstallTimestamp();
                    if (latestInstallTimestamp < latestInstallTimestamp2) {
                        next = next2;
                        latestInstallTimestamp = latestInstallTimestamp2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        InstallReferrerResult installReferrerResult = (InstallReferrerResult) obj;
        List listS0 = CollectionsKt.m123355s0(list);
        if ((listS0 instanceof Collection) && listS0.isEmpty()) {
            return installReferrerResult;
        }
        Iterator it4 = listS0.iterator();
        while (it4.hasNext()) {
            if (Intrinsics.m123810e(((InstallReferrerResult) it4.next()).getAppStore(), EnumC35159v.Meta_Install_Referrer.m105251b())) {
                Intrinsics.m123812g(installReferrerResult);
                return m25071i(allReferrers, installReferrerResult);
            }
        }
        return installReferrerResult;
    }

    /* renamed from: f */
    public static final Object m25068f(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new d(context, null), continuation);
    }

    /* renamed from: g */
    public static final Object m25069g(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new e(context, null), continuation);
    }

    /* renamed from: h */
    public static final Object m25070h(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new f(context, null), continuation);
    }

    /* renamed from: i */
    public static final InstallReferrerResult m25071i(List<InstallReferrerResult> list, InstallReferrerResult installReferrerResult) {
        Object next;
        Object next2;
        Object next3;
        List<InstallReferrerResult> list2 = list;
        Iterator it = CollectionsKt.m123355s0(list2).iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it.next();
            if (Intrinsics.m123810e(((InstallReferrerResult) next2).getAppStore(), EnumC35159v.Meta_Install_Referrer.m105251b())) {
                break;
            }
        }
        InstallReferrerResult installReferrerResult2 = (InstallReferrerResult) next2;
        Intrinsics.m123812g(installReferrerResult2);
        if (installReferrerResult2.getIsClickThrough()) {
            return (Intrinsics.m123810e(installReferrerResult.getAppStore(), EnumC35159v.Google_Play_Store.m105251b()) && installReferrerResult.getLatestClickTimestamp() == installReferrerResult2.getLatestClickTimestamp()) ? installReferrerResult2 : installReferrerResult;
        }
        Iterator it4 = CollectionsKt.m123355s0(list2).iterator();
        while (true) {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            if (Intrinsics.m123810e(((InstallReferrerResult) next3).getAppStore(), EnumC35159v.Google_Play_Store.m105251b())) {
                break;
            }
        }
        InstallReferrerResult installReferrerResult3 = (InstallReferrerResult) next3;
        if (installReferrerResult3 != null && installReferrerResult3.getLatestClickTimestamp() == 0) {
            return installReferrerResult2;
        }
        List listS0 = CollectionsKt.m123355s0(list2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (!Intrinsics.m123810e(((InstallReferrerResult) obj).getAppStore(), EnumC35159v.Meta_Install_Referrer.m105251b())) {
                arrayList.add(obj);
            }
        }
        Iterator it5 = arrayList.iterator();
        if (it5.hasNext()) {
            next = it5.next();
            if (it5.hasNext()) {
                long latestInstallTimestamp = ((InstallReferrerResult) next).getLatestInstallTimestamp();
                do {
                    Object next4 = it5.next();
                    long latestInstallTimestamp2 = ((InstallReferrerResult) next4).getLatestInstallTimestamp();
                    if (latestInstallTimestamp < latestInstallTimestamp2) {
                        next = next4;
                        latestInstallTimestamp = latestInstallTimestamp2;
                    }
                } while (it5.hasNext());
            }
        }
        return (InstallReferrerResult) next;
    }

    /* renamed from: j */
    public static final InstallReferrerResult m25072j(Context context, String str) {
        String str2 = "content://com.facebook.katana.provider.InstallReferrerProvider/" + str;
        InstallReferrerResult installReferrerResultM25073k = m25073k(context, str2);
        InstallReferrerResult installReferrerResultM25073k2 = m25073k(context, "content://com.instagram.contentprovider.InstallReferrerProvider/" + str);
        return (installReferrerResultM25073k == null || installReferrerResultM25073k2 == null) ? installReferrerResultM25073k == null ? installReferrerResultM25073k2 : installReferrerResultM25073k : installReferrerResultM25073k.getLatestClickTimestamp() > installReferrerResultM25073k2.getLatestClickTimestamp() ? installReferrerResultM25073k : installReferrerResultM25073k2;
    }

    /* renamed from: k */
    public static final InstallReferrerResult m25073k(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{"install_referrer", "is_ct", "actual_timestamp"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst()) {
                C35134i.m105067a("getMetaInstallReferrerDetails - cursor is empty or null for provider " + str);
                CloseableKt.m123703a(cursorQuery, null);
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("actual_timestamp");
            int columnIndex2 = cursorQuery.getColumnIndex("is_ct");
            int columnIndex3 = cursorQuery.getColumnIndex("install_referrer");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                long j14 = cursorQuery.getLong(columnIndex);
                boolean z14 = cursorQuery.getInt(columnIndex2) == 1;
                String string = cursorQuery.getString(columnIndex3);
                try {
                    String strDecode = URLDecoder.decode(string, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strDecode, "decode(installReferrerString, \"UTF-8\")");
                    String strC1 = StringsKt.m130318c1(strDecode, "utm_content=", "");
                    if (strC1.length() == 0) {
                        C35134i.m105077m("getMetaInstallReferrerDetails - utm_content is empty for provider " + str);
                        CloseableKt.m123703a(cursorQuery, null);
                        return null;
                    }
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("getMetaInstallReferrerDetails - Got Meta Install Referrer as ");
                    sb4.append(z14 ? "click-through" : "view-through");
                    sb4.append(" from provider ");
                    sb4.append(str);
                    sb4.append(": ");
                    sb4.append(string);
                    C35134i.m105070d(sb4.toString());
                    try {
                        InstallReferrerResult installReferrerResult = new InstallReferrerResult(EnumC35159v.Meta_Install_Referrer.m105251b(), new JSONObject(strC1).getLong("t"), string, j14, z14);
                        CloseableKt.m123703a(cursorQuery, null);
                        return installReferrerResult;
                    } catch (JSONException e14) {
                        C35134i.m105077m("getMetaInstallReferrerDetails - JSONException in queryProvider: " + e14);
                        CloseableKt.m123703a(cursorQuery, null);
                        return null;
                    }
                } catch (IllegalArgumentException e15) {
                    C35134i.m105077m("getMetaInstallReferrerDetails - Error decoding URL: " + e15);
                    CloseableKt.m123703a(cursorQuery, null);
                    return null;
                }
            }
            C35134i.m105077m("getMetaInstallReferrerDetails - Required column not found in cursor for provider " + str);
            CloseableKt.m123703a(cursorQuery, null);
            return null;
        } finally {
        }
    }
}
