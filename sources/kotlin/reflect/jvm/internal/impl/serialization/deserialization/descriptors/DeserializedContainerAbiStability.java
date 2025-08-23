package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DeserializedContainerSource.kt */
/* loaded from: classes11.dex */
public final class DeserializedContainerAbiStability {

    /* renamed from: d */
    public static final DeserializedContainerAbiStability f163630d = new DeserializedContainerAbiStability("STABLE", 0);

    /* renamed from: e */
    public static final DeserializedContainerAbiStability f163631e = new DeserializedContainerAbiStability("UNSTABLE", 1);

    /* renamed from: f */
    public static final /* synthetic */ DeserializedContainerAbiStability[] f163632f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f163633g;

    static {
        DeserializedContainerAbiStability[] deserializedContainerAbiStabilityArrM129264a = m129264a();
        f163632f = deserializedContainerAbiStabilityArrM129264a;
        f163633g = EnumEntriesKt.m123683a(deserializedContainerAbiStabilityArrM129264a);
    }

    public DeserializedContainerAbiStability(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ DeserializedContainerAbiStability[] m129264a() {
        return new DeserializedContainerAbiStability[]{f163630d, f163631e};
    }

    public static DeserializedContainerAbiStability valueOf(String str) {
        return (DeserializedContainerAbiStability) Enum.valueOf(DeserializedContainerAbiStability.class, str);
    }

    public static DeserializedContainerAbiStability[] values() {
        return (DeserializedContainerAbiStability[]) f163632f.clone();
    }
}
