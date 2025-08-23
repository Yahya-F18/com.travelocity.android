package p257g1;

import androidx.compose.p019ui.graphics.AbstractC3179h1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21062h;
import p165d1.C21065k;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;

/* compiled from: GraphicsLayer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lf1/f;", "Lg1/c;", "graphicsLayer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;Lg1/c;)V", "Landroidx/compose/ui/graphics/h1;", "outline", "b", "(Lg1/c;Landroidx/compose/ui/graphics/h1;)V", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g1.e */
/* loaded from: classes.dex */
public final class C28693e {
    /* renamed from: a */
    public static final void m85562a(@NotNull InterfaceC26244f interfaceC26244f, @NotNull C28691c c28691c) {
        c28691c.m85503h(interfaceC26244f.getDrawContext().mo77857b(), interfaceC26244f.getDrawContext().getGraphicsLayer());
    }

    /* renamed from: b */
    public static final void m85563b(@NotNull C28691c c28691c, @NotNull AbstractC3179h1 abstractC3179h1) {
        if (abstractC3179h1 instanceof AbstractC3179h1.b) {
            AbstractC3179h1.b bVar = (AbstractC3179h1.b) abstractC3179h1;
            c28691c.m85483R(C21062h.m61909a(bVar.m13349b().m61930o(), bVar.m13349b().m61933r()), C21068n.m61976a(bVar.m13349b().m61937v(), bVar.m13349b().m61929n()));
            return;
        }
        if (abstractC3179h1 instanceof AbstractC3179h1.a) {
            c28691c.m85480O(((AbstractC3179h1.a) abstractC3179h1).getPath());
            return;
        }
        if (abstractC3179h1 instanceof AbstractC3179h1.c) {
            AbstractC3179h1.c cVar = (AbstractC3179h1.c) abstractC3179h1;
            if (cVar.getRoundRectPath() != null) {
                c28691c.m85480O(cVar.getRoundRectPath());
            } else {
                C21065k roundRect = cVar.getRoundRect();
                c28691c.m85488W(C21062h.m61909a(roundRect.getLeft(), roundRect.getTop()), C21068n.m61976a(roundRect.m61954j(), roundRect.m61948d()), C21055a.m61862f(roundRect.getBottomLeftCornerRadius()));
            }
        }
    }
}
