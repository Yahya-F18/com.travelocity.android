package androidx.compose.material;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84098n;

/* compiled from: SnackbarHost.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR/\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/material/h3;", "", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "actionLabel", "Landroidx/compose/material/f3;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "Landroidx/compose/material/i3;", "d", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/f3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Liw3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liw3/a;", "mutex", "Landroidx/compose/material/d3;", "<set-?>", "b", "Ln0/i1;", "()Landroidx/compose/material/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/material/d3;)V", "currentSnackbarData", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.h3 */
/* loaded from: classes.dex */
public final class C2749h3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a mutex = C35705g.m106817b(false, 1, null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentSnackbarData = C53513x2.m167685f(null, null, 2, null);

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/material/h3$a;", "Landroidx/compose/material/d3;", "", GrowthMobileProviderImpl.MESSAGE, "actionLabel", "Landroidx/compose/material/f3;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "Lxv3/n;", "Landroidx/compose/material/i3;", "continuation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/f3;Lxv3/n;)V", "", "performAction", "()V", "dismiss", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "b", "getActionLabel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/material/f3;", "getDuration", "()Landroidx/compose/material/f3;", "d", "Lxv3/n;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.h3$a */
    public static final class a implements InterfaceC2728d3 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String message;

        /* renamed from: b, reason: from kotlin metadata */
        public final String actionLabel;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final EnumC2739f3 duration;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84098n<EnumC2754i3> continuation;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull String str, String str2, @NotNull EnumC2739f3 enumC2739f3, @NotNull InterfaceC84098n<? super EnumC2754i3> interfaceC84098n) {
            this.message = str;
            this.actionLabel = str2;
            this.duration = enumC2739f3;
            this.continuation = interfaceC84098n;
        }

        @Override // androidx.compose.material.InterfaceC2728d3
        public void dismiss() {
            if (this.continuation.mo106808a()) {
                InterfaceC84098n<EnumC2754i3> interfaceC84098n = this.continuation;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(EnumC2754i3.Dismissed));
            }
        }

        @Override // androidx.compose.material.InterfaceC2728d3
        public String getActionLabel() {
            return this.actionLabel;
        }

        @Override // androidx.compose.material.InterfaceC2728d3
        @NotNull
        public EnumC2739f3 getDuration() {
            return this.duration;
        }

        @Override // androidx.compose.material.InterfaceC2728d3
        @NotNull
        public String getMessage() {
            return this.message;
        }

        @Override // androidx.compose.material.InterfaceC2728d3
        public void performAction() {
            if (this.continuation.mo106808a()) {
                InterfaceC84098n<EnumC2754i3> interfaceC84098n = this.continuation;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(EnumC2754i3.ActionPerformed));
            }
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.SnackbarHostState", m123675f = "SnackbarHost.kt", m123676l = {387, 390}, m123677m = "showSnackbar")
    /* renamed from: androidx.compose.material.h3$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f14722d;

        /* renamed from: e */
        public Object f14723e;

        /* renamed from: f */
        public Object f14724f;

        /* renamed from: g */
        public Object f14725g;

        /* renamed from: h */
        public Object f14726h;

        /* renamed from: i */
        public Object f14727i;

        /* renamed from: j */
        public /* synthetic */ Object f14728j;

        /* renamed from: l */
        public int f14730l;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14728j = obj;
            this.f14730l |= Integer.MIN_VALUE;
            return C2749h3.this.m10862d(null, null, null, this);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ Object m10859e(C2749h3 c2749h3, String str, String str2, EnumC2739f3 enumC2739f3, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            enumC2739f3 = EnumC2739f3.Short;
        }
        return c2749h3.m10862d(str, str2, enumC2739f3, continuation);
    }

    /* renamed from: b */
    public final InterfaceC2728d3 m10860b() {
        return (InterfaceC2728d3) this.currentSnackbarData.getValue();
    }

    /* renamed from: c */
    public final void m10861c(InterfaceC2728d3 interfaceC2728d3) {
        this.currentSnackbarData.setValue(interfaceC2728d3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10862d(@org.jetbrains.annotations.NotNull java.lang.String r8, java.lang.String r9, @org.jetbrains.annotations.NotNull androidx.compose.material.EnumC2739f3 r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.compose.material.EnumC2754i3> r11) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2749h3.m10862d(java.lang.String, java.lang.String, androidx.compose.material.f3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
