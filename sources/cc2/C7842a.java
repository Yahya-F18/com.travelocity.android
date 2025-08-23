package cc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import sy.PropertyUnitCategorization;

/* compiled from: TnlFieldExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00050\u0000¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, m122960d2 = {"", "Liv/b$r0;", "", "b", "(Ljava/util/List;)Ljava/lang/Boolean;", "Lsy/np$x0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cc2.a */
/* loaded from: classes19.dex */
public final class C7842a {
    /* renamed from: a */
    public static final Boolean m32295a(@NotNull List<PropertyUnitCategorization.TnlField> list) {
        Object next;
        String value;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((PropertyUnitCategorization.TnlField) next).getKey(), "disableFeeInclusiveMessaging")) {
                break;
            }
        }
        PropertyUnitCategorization.TnlField tnlField = (PropertyUnitCategorization.TnlField) next;
        if (tnlField == null || (value = tnlField.getValue()) == null) {
            return null;
        }
        return Boolean.valueOf(Boolean.parseBoolean(value));
    }

    /* renamed from: b */
    public static final Boolean m32296b(@NotNull List<PropertySearchQuery.TnlField> list) {
        Object next;
        PropertySearchQuery.OnGraphQLPair onGraphQLPair;
        String value;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((PropertySearchQuery.TnlField) next).getOnGraphQLPair().getKey(), "disableFeeInclusiveMessaging")) {
                break;
            }
        }
        PropertySearchQuery.TnlField tnlField = (PropertySearchQuery.TnlField) next;
        if (tnlField == null || (onGraphQLPair = tnlField.getOnGraphQLPair()) == null || (value = onGraphQLPair.getValue()) == null) {
            return null;
        }
        return Boolean.valueOf(Boolean.parseBoolean(value));
    }
}
