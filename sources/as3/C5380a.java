package as3;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import du3.C23268a;
import io.branch.referral.C35134i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: AdvertisingIds.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a)\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m122960d2 = {"Landroid/content/Context;", "context", "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;", "b", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/huawei/hms/ads/identifier/AdvertisingIdClient$Info;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Pair;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Branch-SDK_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: as3.a */
/* loaded from: classes11.dex */
public final class C5380a {

    /* compiled from: AdvertisingIds.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Pair;", "", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lxv3/o0;)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.AdvertisingIdsKt$getAmazonFireAdvertisingInfoObject$2", m123675f = "AdvertisingIds.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: as3.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Pair<? extends Integer, ? extends String>>, Object> {

        /* renamed from: d */
        public int f29063d;

        /* renamed from: e */
        public final /* synthetic */ Context f29064e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29064e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f29064e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Pair<? extends Integer, ? extends String>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super Pair<Integer, String>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f29063d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                ContentResolver contentResolver = this.f29064e.getContentResolver();
                return new Pair(Boxing.m123672d(Settings.Secure.getInt(contentResolver, "limit_ad_tracking")), Settings.Secure.getString(contentResolver, "advertising_id"));
            } catch (Exception e14) {
                C35134i.m105077m("Caught getAmazonFireAdvertisingInfo exception: " + e14);
                return null;
            }
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Pair<Integer, String>> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AdvertisingIds.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;", "<anonymous>", "(Lxv3/o0;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.AdvertisingIdsKt$getGoogleAdvertisingInfoObject$2", m123675f = "AdvertisingIds.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: as3.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AdvertisingIdClient.Info>, Object> {

        /* renamed from: d */
        public int f29065d;

        /* renamed from: e */
        public final /* synthetic */ Context f29066e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f29066e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f29066e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f29065d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                return AdvertisingIdClient.getAdvertisingIdInfo(this.f29066e);
            } catch (Exception e14) {
                C35134i.m105077m("Caught getGoogleAdvertisingInfoObject exception: " + e14);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AdvertisingIdClient.Info> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AdvertisingIds.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/huawei/hms/ads/identifier/AdvertisingIdClient$Info;", "<anonymous>", "(Lxv3/o0;)Lcom/huawei/hms/ads/identifier/AdvertisingIdClient$Info;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.AdvertisingIdsKt$getHuaweiAdvertisingInfoObject$2", m123675f = "AdvertisingIds.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: as3.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AdvertisingIdClient.Info>, Object> {

        /* renamed from: d */
        public int f29067d;

        /* renamed from: e */
        public final /* synthetic */ Context f29068e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f29068e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f29068e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f29067d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                return com.huawei.hms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(this.f29068e);
            } catch (Exception e14) {
                C35134i.m105077m("Caught getHuaweiAdvertisingInfoObject exception: " + e14);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AdvertisingIdClient.Info> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final Object m25057a(@NotNull Context context, @NotNull Continuation<? super Pair<Integer, String>> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new a(context, null), continuation);
    }

    /* renamed from: b */
    public static final Object m25058b(@NotNull Context context, @NotNull Continuation<? super AdvertisingIdClient.Info> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new b(context, null), continuation);
    }

    /* renamed from: c */
    public static final Object m25059c(@NotNull Context context, @NotNull Continuation<? super AdvertisingIdClient.Info> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new c(context, null), continuation);
    }
}
