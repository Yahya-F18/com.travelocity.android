package p501p1;

import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42757f;
import p396l2.InterfaceC42755d;
import p461o1.C56809a;

/* compiled from: LayoutNode.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/m;", "b", "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/node/m;", "Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll2/d;", "DefaultDensity", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.e0 */
/* loaded from: classes.dex */
public final class C59261e0 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC42755d f235548a = C42757f.m134756b(1.0f, 0.0f, 2, null);

    @NotNull
    /* renamed from: b */
    public static final InterfaceC3387m m185254b(@NotNull LayoutNode layoutNode) {
        InterfaceC3387m owner = layoutNode.getOwner();
        if (owner != null) {
            return owner;
        }
        C56809a.m177184c("LayoutNode should be attached to an owner");
        throw new KotlinNothingValueException();
    }
}
