package com.expedia.bookings.androidcommon.socialshare;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oq2.C58246s;
import oq2.ShareBannerData;
import oq2.SocialShareButtonBannerData;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareBannerComponent.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ay\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Loq2/a;", "data", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "viewModel", "", "pageName", "Loq2/u;", "socialShareButtonBannerData", "Lkotlin/Function0;", "", "onShareSheetOpened", "onShareSheetDismissed", "lob", "bannerPosition", "onShare", "ShareBannerComponent", "(Loq2/a;Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;Ljava/lang/String;Loq2/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "onClose", "(Landroidx/compose/ui/Modifier;Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ShareBannerComponentKt {

    /* compiled from: ShareBannerComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt$ShareBannerComponent$3 */
    public static final class C105603 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $bannerPosition;
        final /* synthetic */ ShareBannerData $data;
        final /* synthetic */ String $lob;
        final /* synthetic */ Function0<Unit> $onShare;
        final /* synthetic */ Function0<Unit> $onShareSheetDismissed;
        final /* synthetic */ Function0<Unit> $onShareSheetOpened;
        final /* synthetic */ String $pageName;
        final /* synthetic */ SocialShareButtonBannerData $socialShareButtonBannerData;
        final /* synthetic */ ShareBannerViewModel $viewModel;

        public C105603(ShareBannerData shareBannerData, SocialShareButtonBannerData socialShareButtonBannerData, Function0<Unit> function0, Function0<Unit> function02, ShareBannerViewModel shareBannerViewModel, String str, String str2, String str3, Function0<Unit> function03) {
            this.$data = shareBannerData;
            this.$socialShareButtonBannerData = socialShareButtonBannerData;
            this.$onShareSheetOpened = function0;
            this.$onShareSheetDismissed = function02;
            this.$viewModel = shareBannerViewModel;
            this.$pageName = str;
            this.$lob = str2;
            this.$bannerPosition = str3;
            this.$onShare = function03;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ShareBannerViewModel shareBannerViewModel, String str, String str2, String str3) {
            shareBannerViewModel.setShowValue(false);
            shareBannerViewModel.trackCloseEvent(str, str2, str3);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function0 function0, ShareBannerViewModel shareBannerViewModel, String str, String str2, String str3) {
            function0.invoke();
            shareBannerViewModel.trackShareEvent(str, str2, str3);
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
                C3049b.m12472S(2135580205, i14, -1, "com.expedia.bookings.androidcommon.socialshare.ShareBannerComponent.<anonymous> (ShareBannerComponent.kt:25)");
            }
            ShareBannerData shareBannerData = this.$data;
            SocialShareButtonBannerData socialShareButtonBannerData = this.$socialShareButtonBannerData;
            Function0<Unit> function0 = this.$onShareSheetOpened;
            Function0<Unit> function02 = this.$onShareSheetDismissed;
            interfaceC3048a.mo12271u(-796151680);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12268t(this.$pageName) | interfaceC3048a.mo12268t(this.$lob) | interfaceC3048a.mo12268t(this.$bannerPosition);
            final ShareBannerViewModel shareBannerViewModel = this.$viewModel;
            final String str = this.$pageName;
            final String str2 = this.$lob;
            final String str3 = this.$bannerPosition;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.socialshare.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShareBannerComponentKt.C105603.invoke$lambda$1$lambda$0(shareBannerViewModel, str, str2, str3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function03 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-796146976);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onShare) | interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12268t(this.$pageName) | interfaceC3048a.mo12268t(this.$lob) | interfaceC3048a.mo12268t(this.$bannerPosition);
            final Function0<Unit> function04 = this.$onShare;
            final ShareBannerViewModel shareBannerViewModel2 = this.$viewModel;
            final String str4 = this.$pageName;
            final String str5 = this.$lob;
            final String str6 = this.$bannerPosition;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function05 = new Function0() { // from class: com.expedia.bookings.androidcommon.socialshare.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShareBannerComponentKt.C105603.invoke$lambda$3$lambda$2(function04, shareBannerViewModel2, str4, str5, str6);
                    }
                };
                interfaceC3048a.mo12187I(function05);
                objMo12199O2 = function05;
            }
            interfaceC3048a.mo12262r();
            C58246s.m182199w(null, shareBannerData, socialShareButtonBannerData, function0, function02, function03, (Function0) objMo12199O2, interfaceC3048a, (SocialShareButtonBannerData.f231712e << 6) | (ShareBannerData.f231588e << 3), 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShareBannerComponent(@org.jetbrains.annotations.NotNull final oq2.ShareBannerData r19, @org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, oq2.SocialShareButtonBannerData r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, java.lang.String r25, java.lang.String r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt.ShareBannerComponent(oq2.a, com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel, java.lang.String, oq2.u, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBannerComponent$lambda$4(ShareBannerData shareBannerData, ShareBannerViewModel shareBannerViewModel, String str, SocialShareButtonBannerData socialShareButtonBannerData, Function0 function0, Function0 function02, String str2, String str3, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ShareBannerComponent(shareBannerData, shareBannerViewModel, str, socialShareButtonBannerData, function0, function02, str2, str3, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBannerComponent$lambda$6$lambda$5(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBannerComponent$lambda$8$lambda$7(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBannerComponent$lambda$9(Modifier modifier, ShareBannerProvider shareBannerProvider, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ShareBannerComponent(modifier, shareBannerProvider, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ShareBannerComponent(Modifier modifier, @NotNull final ShareBannerProvider shareBannerProvider, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> onShare, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(shareBannerProvider, "shareBannerProvider");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onShare, "onShare");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-880742168);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(shareBannerProvider) : interfaceC3048aMo12172C.mo12203Q(shareBannerProvider) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onShare) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-880742168, i16, -1, "com.expedia.bookings.androidcommon.socialshare.ShareBannerComponent (ShareBannerComponent.kt:48)");
            }
            ShareBannerData shareBannerData = shareBannerProvider.getShareBannerData();
            interfaceC3048aMo12172C.mo12271u(-128010192);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.socialshare.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShareBannerComponentKt.ShareBannerComponent$lambda$6$lambda$5(onClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-128009080);
            boolean z15 = (i16 & 7168) == 2048;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.socialshare.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShareBannerComponentKt.ShareBannerComponent$lambda$8$lambda$7(onShare);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C58246s.m182199w(modifier2, shareBannerData, null, null, null, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i16 & 14) | (ShareBannerData.f231588e << 3), 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier3 = modifier2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.socialshare.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareBannerComponentKt.ShareBannerComponent$lambda$9(modifier3, shareBannerProvider, onClose, onShare, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
