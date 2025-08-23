package p501p1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.AbstractC53474o;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: CompositionLocalConsumerModifierNode.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"T", "Lp1/e;", "Ln0/o;", ImagesContract.LOCAL, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/e;Ln0/o;)Ljava/lang/Object;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.f */
/* loaded from: classes.dex */
public final class C59263f {
    /* renamed from: a */
    public static final <T> T m185257a(@NotNull InterfaceC59260e interfaceC59260e, @NotNull AbstractC53474o<T> abstractC53474o) {
        if (!interfaceC59260e.getNode().getIsAttached()) {
            C56809a.m177183b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        return (T) C59269h.m185271m(interfaceC59260e).getCompositionLocalMap().mo167597a(abstractC53474o);
    }
}
