package ly2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21142b1;
import p166d2.InterfaceC21154h0;
import p166d2.TransformedText;
import p724x1.C81400d;

/* compiled from: ColorsTransformation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lly2/l;", "Ld2/b1;", "", "", "wordsToHighlight", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_LINK_COLOR, "<init>", "(Ljava/util/List;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ld2/z0;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly2.l */
/* loaded from: classes2.dex */
public final class C45682l implements InterfaceC21142b1 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> wordsToHighlight;

    /* renamed from: c, reason: from kotlin metadata */
    public final long linkColor;

    public /* synthetic */ C45682l(List list, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, j14);
    }

    @Override // p166d2.InterfaceC21142b1
    @NotNull
    /* renamed from: a */
    public TransformedText mo28191a(@NotNull C81400d text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new TransformedText(C45684n.m143944a(text.toString(), this.wordsToHighlight, this.linkColor, "URL"), InterfaceC21154h0.INSTANCE.m62075a());
    }

    public C45682l(List<String> wordsToHighlight, long j14) {
        Intrinsics.checkNotNullParameter(wordsToHighlight, "wordsToHighlight");
        this.wordsToHighlight = wordsToHighlight;
        this.linkColor = j14;
    }
}
