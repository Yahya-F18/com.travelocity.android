package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;
import p227f2.C26267e;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;

/* compiled from: ParagraphIntrinsics.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "", "Lx1/d$c;", "Lx1/e0;", "spanStyles", "Lx1/x;", "placeholders", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "Lx1/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lx1/v0;Ljava/util/List;Ljava/util/List;Ll2/d;Lc2/n$b;)Lx1/s;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.t */
/* loaded from: classes.dex */
public final class C81432t {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC81430s m257752a(@NotNull String str, @NotNull TextStyle textStyle, @NotNull List<C81400d.Range<SpanStyle>> list, @NotNull List<C81400d.Range<Placeholder>> list2, @NotNull InterfaceC42755d interfaceC42755d, @NotNull AbstractC7402n.b bVar) {
        return C26267e.m77994a(str, textStyle, list, list2, interfaceC42755d, bVar);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC81430s m257753b(String str, TextStyle textStyle, List list, List list2, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            list = C41063f.m123527n();
        }
        List list3 = list;
        if ((i14 & 8) != 0) {
            list2 = C41063f.m123527n();
        }
        return m257752a(str, textStyle, list3, list2, interfaceC42755d, bVar);
    }
}
