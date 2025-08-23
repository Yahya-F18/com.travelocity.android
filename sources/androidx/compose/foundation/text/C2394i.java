package androidx.compose.foundation.text;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextMenu.android.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.i */
/* loaded from: classes.dex */
public final class C2394i extends Lambda implements Function2<InterfaceC3048a, Integer, String> {

    /* renamed from: d */
    public final /* synthetic */ EnumC2380f0 f12429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2394i(EnumC2380f0 enumC2380f0) {
        super(2);
        this.f12429d = enumC2380f0;
    }

    @NotNull
    /* renamed from: a */
    public final String m9033a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1451087197);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1451087197, i14, -1, "androidx.compose.foundation.text.TextItem.<anonymous> (ContextMenu.android.kt:98)");
        }
        String strM8979b = this.f12429d.m8979b(interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM8979b;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ String invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        return m9033a(interfaceC3048a, num.intValue());
    }
}
