package kotlin;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: ProfileViewModelFactory.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 176)
/* renamed from: zv1.l0 */
/* loaded from: classes18.dex */
public final class C88674l0 implements Function0<String> {

    /* renamed from: d */
    public static final C88674l0 f366840d = new C88674l0();

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return UUID.randomUUID().toString();
    }
}
