package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationVectors.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0090\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0005R\u001a\u0010#\u001a\u00020\u000b8\u0010X\u0090D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u001b¨\u0006$"}, m122960d2 = {"Lv/m;", "Lv/q;", "", "initVal", "<init>", "(F)V", "", "d", "()V", "g", "()Lv/m;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)F", "value", "e", "(IF)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "<set-?>", "F", PhoneLaunchActivity.TAG, "()F", "setValue$animation_core_release", "b", "I", "size", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.m */
/* loaded from: classes.dex */
public final class C76926m extends AbstractC76942q {

    /* renamed from: a, reason: from kotlin metadata */
    public float value;

    /* renamed from: b, reason: from kotlin metadata */
    public final int size;

    public C76926m(float f14) {
        super(null);
        this.value = f14;
        this.size = 1;
    }

    @Override // kotlin.AbstractC76942q
    /* renamed from: a */
    public float mo241032a(int index) {
        if (index == 0) {
            return this.value;
        }
        return 0.0f;
    }

    @Override // kotlin.AbstractC76942q
    /* renamed from: b, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.AbstractC76942q
    /* renamed from: d */
    public void mo241035d() {
        this.value = 0.0f;
    }

    @Override // kotlin.AbstractC76942q
    /* renamed from: e */
    public void mo241036e(int index, float value) {
        if (index == 0) {
            this.value = value;
        }
    }

    public boolean equals(Object other) {
        return (other instanceof C76926m) && ((C76926m) other).value == this.value;
    }

    /* renamed from: f, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    @Override // kotlin.AbstractC76942q
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C76926m mo241034c() {
        return new C76926m(0.0f);
    }

    public int hashCode() {
        return Float.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "AnimationVector1D: value = " + this.value;
    }
}
