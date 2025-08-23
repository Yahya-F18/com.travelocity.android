package com.expedia.bookings.utils.raf;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bg.InlineNotification;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.features.Feature;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.IRAFGraphqlServiceRepo;
import com.expedia.bookings.utils.navigation.ReferFriendLauncher;
import com.expedia.bookings.utils.raf.ReferFriendHelper;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import java.util.List;
import kotlin.C20486m1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rr1.IconVO;
import sb3.EnumC68177b;

/* compiled from: ReferFriendHelper.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001/B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010 \u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0007¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020&2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/utils/raf/ReferFriendHelper;", "", "Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "rafGraphqlServiceRepo", "Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;", "referFriendLauncher", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "<init>", "(Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Law3/i;", "Lcom/expedia/bookings/utils/raf/ReferFriendItem;", "fetchReferralFriendData", "()Law3/i;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", Navigation.CAR_SEARCH_PARAMS, "fetchReferralFriendDataWithParams", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "referFriendViewModel", "", "showBorder", "Lsb3/b;", "background", "", "pageLocation", "Lkotlin/Function0;", "", "onClick", "SetUpComposableComponent", "(Lcom/expedia/bookings/utils/raf/ReferFriendItem;ZLsb3/b;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/bookings/features/Feature;", "featureFlag", "shouldShowReferFriendCard", "(Lcom/expedia/bookings/features/Feature;)Z", "Landroid/content/Context;", "context", "goToReferFriendActivityTripsList", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "OnClickListener", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ReferFriendHelper {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final IRAFGraphqlServiceRepo rafGraphqlServiceRepo;

    @NotNull
    private final ReferFriendLauncher referFriendLauncher;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    /* compiled from: ReferFriendHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/utils/raf/ReferFriendHelper$OnClickListener;", "", "onClick", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface OnClickListener {
        void onClick();
    }

    /* compiled from: ReferFriendHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.utils.raf.ReferFriendHelper$SetUpComposableComponent$1 */
    public static final class C129311 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ EnumC68177b $background;
        final /* synthetic */ Function0<Unit> $onClick;
        final /* synthetic */ String $pageLocation;
        final /* synthetic */ ReferFriendItem $referFriendViewModel;
        final /* synthetic */ boolean $showBorder;
        final /* synthetic */ ReferFriendHelper this$0;

        public C129311(ReferFriendItem referFriendItem, ReferFriendHelper referFriendHelper, String str, Function0<Unit> function0, boolean z14, EnumC68177b enumC68177b) {
            this.$referFriendViewModel = referFriendItem;
            this.this$0 = referFriendHelper;
            this.$pageLocation = str;
            this.$onClick = function0;
            this.$showBorder = z14;
            this.$background = enumC68177b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ReferFriendHelper referFriendHelper, Context context, String str, Function0 function0) {
            referFriendHelper.referFriendLauncher.goToReferFriendActivity(context, Constants.PACKAGE_NAME_INVITE_FRIEND_ACTIVITY, str);
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1375593876, i14, -1, "com.expedia.bookings.utils.raf.ReferFriendHelper.SetUpComposableComponent.<anonymous> (ReferFriendHelper.kt:66)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String title = this.$referFriendViewModel.getTitle();
            String body = this.$referFriendViewModel.getBody();
            if (body == null) {
                body = "";
            }
            IconVO iconVO = new IconVO(C10001R.drawable.ic_referral_card_icon, null, null, null, null, null, 62, null);
            Modifier modifierStorefrontPadding = ReferFriendHelperKt.storefrontPadding(Modifier.INSTANCE, 0, interfaceC3048a, 6, 1);
            interfaceC3048a.mo12271u(1287187402);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12268t(this.$pageLocation) | interfaceC3048a.mo12268t(this.$onClick);
            final ReferFriendHelper referFriendHelper = this.this$0;
            final String str = this.$pageLocation;
            final Function0<Unit> function0 = this.$onClick;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.utils.raf.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReferFriendHelper.C129311.invoke$lambda$1$lambda$0(referFriendHelper, context, str, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C20486m1.m59757z(modifierStorefrontPadding, title, body, iconVO, (Function0) objMo12199O, this.$showBorder, null, null, null, null, null, null, null, null, null, null, null, this.$background, false, interfaceC3048a, 1572864, 0, 393088);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ReferFriendHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.raf.ReferFriendHelper", m123675f = "ReferFriendHelper.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "fetchReferralFriendDataWithParams")
    /* renamed from: com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendDataWithParams$1 */
    public static final class C129321 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C129321(Continuation<? super C129321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReferFriendHelper.this.fetchReferralFriendDataWithParams(null, this);
        }
    }

    public ReferFriendHelper(@NotNull IRAFGraphqlServiceRepo rafGraphqlServiceRepo, @NotNull ReferFriendLauncher referFriendLauncher, @NotNull FeatureSource featureSource, @NotNull IBaseUserStateManager userStateManager, @NotNull ABTestEvaluator abTestEvaluator) {
        Intrinsics.checkNotNullParameter(rafGraphqlServiceRepo, "rafGraphqlServiceRepo");
        Intrinsics.checkNotNullParameter(referFriendLauncher, "referFriendLauncher");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        this.rafGraphqlServiceRepo = rafGraphqlServiceRepo;
        this.referFriendLauncher = referFriendLauncher;
        this.featureSource = featureSource;
        this.userStateManager = userStateManager;
        this.abTestEvaluator = abTestEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetUpComposableComponent$lambda$1(ReferFriendHelper referFriendHelper, ReferFriendItem referFriendItem, boolean z14, EnumC68177b enumC68177b, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        referFriendHelper.SetUpComposableComponent(referFriendItem, z14, enumC68177b, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static /* synthetic */ void goToReferFriendActivityTripsList$default(ReferFriendHelper referFriendHelper, Context context, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        referFriendHelper.goToReferFriendActivityTripsList(context, str);
    }

    public final void SetUpComposableComponent(@NotNull final ReferFriendItem referFriendViewModel, final boolean z14, @NotNull final EnumC68177b background, String str, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final String str2;
        Intrinsics.checkNotNullParameter(referFriendViewModel, "referFriendViewModel");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-578649239);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(referFriendViewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(background) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            String str3 = i17 != 0 ? null : str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-578649239, i16, -1, "com.expedia.bookings.utils.raf.ReferFriendHelper.SetUpComposableComponent (ReferFriendHelper.kt:64)");
            }
            kotlin.Function0.m31514c(C76975c.m241308e(1375593876, true, new C129311(referFriendViewModel, this, str3, onClick, z14, background), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.utils.raf.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReferFriendHelper.SetUpComposableComponent$lambda$1(this.f49473d, referFriendViewModel, z14, background, str2, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final InterfaceC5604i<ReferFriendItem> fetchReferralFriendData() {
        final InterfaceC5604i<List<InlineNotification.SubBody>> surfaceReferralProgramParts = this.rafGraphqlServiceRepo.getSurfaceReferralProgramParts();
        return new InterfaceC5604i<ReferFriendItem>() { // from class: com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1$2 */
            public static final class C129302<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1$2", m123675f = "ReferFriendHelper.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C129302.this.emit(null, this);
                    }
                }

                public C129302(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1.C129302.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r13
                        com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1$2$1 r0 = (com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1.C129302.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1$2$1 r0 = new com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1$2$1
                        r0.<init>(r13)
                    L18:
                        java.lang.Object r13 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r13)
                        goto L81
                    L29:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L31:
                        kotlin.ResultKt.m122984b(r13)
                        aw3.j r11 = r11.$this_unsafeFlow
                        java.util.List r12 = (java.util.List) r12
                        r13 = 0
                        java.lang.Object r12 = kotlin.collections.CollectionsKt.m123365x0(r12, r13)
                        bg.a$j r12 = (bg.InlineNotification.SubBody) r12
                        r2 = 0
                        if (r12 == 0) goto L47
                        bg.a$h r12 = r12.getOnNotificationMultiBody()
                        goto L48
                    L47:
                        r12 = r2
                    L48:
                        if (r12 == 0) goto L56
                        bg.a$k r4 = r12.getTitle()
                        if (r4 == 0) goto L56
                        java.lang.String r4 = r4.getCompleteText()
                        r7 = r4
                        goto L57
                    L56:
                        r7 = r2
                    L57:
                        if (r12 == 0) goto L6b
                        java.util.List r12 = r12.m28229a()
                        if (r12 == 0) goto L6b
                        java.lang.Object r12 = kotlin.collections.CollectionsKt.m123365x0(r12, r13)
                        bg.a$c r12 = (bg.InlineNotification.Body1) r12
                        if (r12 == 0) goto L6b
                        java.lang.String r2 = r12.getCompleteText()
                    L6b:
                        if (r2 != 0) goto L6f
                        java.lang.String r2 = ""
                    L6f:
                        r8 = r2
                        com.expedia.bookings.utils.raf.ReferFriendItem r5 = new com.expedia.bookings.utils.raf.ReferFriendItem
                        r9 = 1
                        r10 = 0
                        r6 = 0
                        r5.<init>(r6, r7, r8, r9, r10)
                        r0.label = r3
                        java.lang.Object r11 = r11.emit(r5, r0)
                        if (r11 != r1) goto L81
                        return r1
                    L81:
                        kotlin.Unit r11 = kotlin.Unit.f159932a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendData$$inlined$map$1.C129302.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super ReferFriendItem> interfaceC5606j, Continuation continuation) {
                Object objCollect = surfaceReferralProgramParts.collect(new C129302(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchReferralFriendDataWithParams(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.utils.raf.ReferFriendItem> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.utils.raf.ReferFriendHelper.C129321
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendDataWithParams$1 r0 = (com.expedia.bookings.utils.raf.ReferFriendHelper.C129321) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendDataWithParams$1 r0 = new com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendDataWithParams$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            kotlin.ResultKt.m122984b(r6)
            goto L54
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            com.expedia.bookings.utils.IRAFGraphqlServiceRepo r4 = r4.rafGraphqlServiceRepo
            aw3.i r4 = r4.getSurfaceReferralProgramPartsWithParams(r5)
            com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendDataWithParams$2 r5 = new com.expedia.bookings.utils.raf.ReferFriendHelper$fetchReferralFriendDataWithParams$2
            r5.<init>()
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r4 = r4.collect(r5, r0)
            if (r4 != r1) goto L53
            return r1
        L53:
            r4 = r6
        L54:
            T r4 = r4.f160328d
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.raf.ReferFriendHelper.fetchReferralFriendDataWithParams(com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void goToReferFriendActivityTripsList(@NotNull Context context, String pageLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.referFriendLauncher.goToReferFriendActivity(context, Constants.PACKAGE_NAME_INVITE_FRIEND_ACTIVITY, pageLocation);
    }

    public final boolean shouldShowReferFriendCard(@NotNull Feature featureFlag) {
        Intrinsics.checkNotNullParameter(featureFlag, "featureFlag");
        boolean zIsFeatureEnabled = this.featureSource.isFeatureEnabled(featureFlag);
        boolean zIsUserAuthenticated = this.userStateManager.isUserAuthenticated();
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest HomeScreenFriendReferralCard = AbacusUtils.HomeScreenFriendReferralCard;
        Intrinsics.checkNotNullExpressionValue(HomeScreenFriendReferralCard, "HomeScreenFriendReferralCard");
        return zIsFeatureEnabled && zIsUserAuthenticated && aBTestEvaluator.isVariant1(HomeScreenFriendReferralCard);
    }
}
