package jk3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: PermissionState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "permission", "Lkotlin/Function1;", "", "", "onPermissionResult", "Ljk3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ljk3/g;", "permissions_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jk3.h */
/* loaded from: classes10.dex */
public final class C37045h {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC37044g m110677a(@NotNull String permission, Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        interfaceC3048a.mo12197N(923020361);
        if ((i15 & 2) != 0) {
            function1 = a.f142130d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(923020361, i14, -1, "com.google.accompanist.permissions.rememberPermissionState (PermissionState.kt:36)");
        }
        C37042e c37042eM110673a = C37043f.m110673a(permission, function1, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c37042eM110673a;
    }

    /* compiled from: PermissionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jk3.h$a */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final a f142130d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m110678a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m110678a(boolean z14) {
        }
    }
}
