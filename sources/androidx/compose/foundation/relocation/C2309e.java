package androidx.compose.foundation.relocation;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BringIntoViewRequester.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0005\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/relocation/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/foundation/relocation/b;", "Landroidx/compose/ui/Modifier;", "bringIntoViewRequester", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/relocation/b;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 5, m122962mv = {1, 8, 0}, m122964xi = 48, m122965xs = "androidx/compose/foundation/relocation/BringIntoViewRequesterKt")
/* renamed from: androidx.compose.foundation.relocation.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C2309e {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC2306b m8652a() {
        return new C2307c();
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m8653b(@NotNull Modifier modifier, @NotNull InterfaceC2306b interfaceC2306b) {
        return modifier.then(new BringIntoViewRequesterElement(interfaceC2306b));
    }
}
