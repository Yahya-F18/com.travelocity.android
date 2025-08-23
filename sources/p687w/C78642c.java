package p687w;

import androidx.compose.foundation.content.ReceiveContentElement;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReceiveContent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lw/d;", "receiveContentListener", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lw/d;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: w.c */
/* loaded from: classes.dex */
public final class C78642c {
    @NotNull
    /* renamed from: a */
    public static final Modifier m246971a(@NotNull Modifier modifier, @NotNull InterfaceC78643d interfaceC78643d) {
        return modifier.then(new ReceiveContentElement(interfaceC78643d));
    }
}
