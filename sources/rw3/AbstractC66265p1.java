package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;

/* compiled from: Tagged.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrw3/p1;", "Lrw3/b3;", "", "<init>", "()V", "Lpw3/f;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b0", "(Lpw3/f;I)Ljava/lang/String;", "nestedName", "c0", "(Ljava/lang/String;)Ljava/lang/String;", "descriptor", "a0", "parentName", "childName", "Z", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.p1 */
/* loaded from: classes11.dex */
public abstract class AbstractC66265p1 extends AbstractC66197b3<String> {
    @NotNull
    /* renamed from: Z */
    public abstract String mo207813Z(@NotNull String parentName, @NotNull String childName);

    @NotNull
    /* renamed from: a0 */
    public abstract String mo207814a0(@NotNull InterfaceC61517f descriptor, int index);

    @Override // rw3.AbstractC66197b3
    @NotNull
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final String mo207641W(@NotNull InterfaceC61517f interfaceC61517f, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        return m207816c0(mo207814a0(interfaceC61517f, i14));
    }

    @NotNull
    /* renamed from: c0 */
    public final String m207816c0(@NotNull String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String strM207640V = m207640V();
        if (strM207640V == null) {
            strM207640V = "";
        }
        return mo207813Z(strM207640V, nestedName);
    }
}
