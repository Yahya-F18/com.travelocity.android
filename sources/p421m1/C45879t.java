package p421m1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.pointer.PointerHoverIconModifierElement;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointerIcon.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lm1/s;", IconElement.JSON_PROPERTY_ICON, "", "overrideDescendants", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lm1/s;Z)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.t */
/* loaded from: classes.dex */
public final class C45879t {
    @NotNull
    /* renamed from: a */
    public static final Modifier m144555a(@NotNull Modifier modifier, @NotNull InterfaceC45878s interfaceC45878s, boolean z14) {
        return modifier.then(new PointerHoverIconModifierElement(interfaceC45878s, z14));
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m144556b(Modifier modifier, InterfaceC45878s interfaceC45878s, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m144555a(modifier, interfaceC45878s, z14);
    }
}
