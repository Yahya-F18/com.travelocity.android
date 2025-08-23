package rw3;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;

/* compiled from: InlineClassDescriptor.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lrw3/s0;", "Lrw3/i2;", "", "name", "Lrw3/n0;", "generatedSerializer", "<init>", "(Ljava/lang/String;Lrw3/n0;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "m", "Z", "isInline", "()Z", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: rw3.s0 */
/* loaded from: classes11.dex */
public final class C66279s0 extends C66231i2 {

    /* renamed from: m, reason: from kotlin metadata */
    public final boolean isInline;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C66279s0(@NotNull String name, @NotNull InterfaceC66254n0<?> generatedSerializer) {
        super(name, generatedSerializer, 1);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(generatedSerializer, "generatedSerializer");
        this.isInline = true;
    }

    @Override // rw3.C66231i2
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C66279s0)) {
            return false;
        }
        InterfaceC61517f interfaceC61517f = (InterfaceC61517f) other;
        if (!Intrinsics.m123810e(getSerialName(), interfaceC61517f.getSerialName())) {
            return false;
        }
        C66279s0 c66279s0 = (C66279s0) other;
        if (!c66279s0.getIsInline() || !Arrays.equals(m207731u(), c66279s0.m207731u()) || getElementsCount() != interfaceC61517f.getElementsCount()) {
            return false;
        }
        int elementsCount = getElementsCount();
        for (int i14 = 0; i14 < elementsCount; i14++) {
            if (!Intrinsics.m123810e(mo192109d(i14).getSerialName(), interfaceC61517f.mo192109d(i14).getSerialName()) || !Intrinsics.m123810e(mo192109d(i14).mo192113h(), interfaceC61517f.mo192109d(i14).mo192113h())) {
                return false;
            }
        }
        return true;
    }

    @Override // rw3.C66231i2
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // rw3.C66231i2, pw3.InterfaceC61517f
    /* renamed from: isInline, reason: from getter */
    public boolean getIsInline() {
        return this.isInline;
    }
}
