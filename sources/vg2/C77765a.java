package vg2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sy.LodgingCategorizedUnit;

/* compiled from: UnitCategorizationTnlFields.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0004\u0018\u00010\u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lvg2/a;", "", "<init>", "()V", "", "Lsy/i4$y;", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vg2.a */
/* loaded from: classes19.dex */
public final class C77765a {

    /* renamed from: a */
    @NotNull
    public static final C77765a f317270a = new C77765a();

    @JvmName
    /* renamed from: a */
    public final String m243899a(List<LodgingCategorizedUnit.TnlField> list, @NotNull String key) {
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((LodgingCategorizedUnit.TnlField) next).getKey(), key)) {
                break;
            }
        }
        LodgingCategorizedUnit.TnlField tnlField = (LodgingCategorizedUnit.TnlField) next;
        if (tnlField != null) {
            return tnlField.getValue();
        }
        return null;
    }
}
