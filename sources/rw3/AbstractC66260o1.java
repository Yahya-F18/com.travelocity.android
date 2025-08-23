package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;

/* compiled from: Tagged.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrw3/o1;", "Lrw3/a3;", "", "<init>", "()V", "Lpw3/f;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "g0", "(Lpw3/f;I)Ljava/lang/String;", "nestedName", "h0", "(Ljava/lang/String;)Ljava/lang/String;", "descriptor", "f0", "parentName", "childName", "e0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "i0", "()Ljava/lang/String;", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.o1 */
/* loaded from: classes11.dex */
public abstract class AbstractC66260o1 extends AbstractC66192a3<String> {
    @NotNull
    /* renamed from: e0 */
    public abstract String mo207795e0(@NotNull String parentName, @NotNull String childName);

    @NotNull
    /* renamed from: f0 */
    public String mo207796f0(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return descriptor.mo192111f(index);
    }

    @Override // rw3.AbstractC66192a3
    @NotNull
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final String mo207586Z(@NotNull InterfaceC61517f interfaceC61517f, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        return m207798h0(mo207796f0(interfaceC61517f, i14));
    }

    @NotNull
    /* renamed from: h0 */
    public final String m207798h0(@NotNull String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String strM207585Y = m207585Y();
        if (strM207585Y == null) {
            strM207585Y = "";
        }
        return mo207795e0(strM207585Y, nestedName);
    }

    @NotNull
    /* renamed from: i0 */
    public final String m207799i0() {
        return m207587a0().isEmpty() ? "$" : CollectionsKt.m123302E0(m207587a0(), TypeaheadConstants.DOT_VALUE, "$.", null, 0, null, null, 60, null);
    }
}
