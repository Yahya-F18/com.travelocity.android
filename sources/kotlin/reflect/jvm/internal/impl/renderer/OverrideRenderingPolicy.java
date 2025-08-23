package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DescriptorRenderer.kt */
/* loaded from: classes11.dex */
public final class OverrideRenderingPolicy {

    /* renamed from: d */
    public static final OverrideRenderingPolicy f163248d = new OverrideRenderingPolicy("RENDER_OVERRIDE", 0);

    /* renamed from: e */
    public static final OverrideRenderingPolicy f163249e = new OverrideRenderingPolicy("RENDER_OPEN", 1);

    /* renamed from: f */
    public static final OverrideRenderingPolicy f163250f = new OverrideRenderingPolicy("RENDER_OPEN_OVERRIDE", 2);

    /* renamed from: g */
    public static final /* synthetic */ OverrideRenderingPolicy[] f163251g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f163252h;

    static {
        OverrideRenderingPolicy[] overrideRenderingPolicyArrM128535a = m128535a();
        f163251g = overrideRenderingPolicyArrM128535a;
        f163252h = EnumEntriesKt.m123683a(overrideRenderingPolicyArrM128535a);
    }

    public OverrideRenderingPolicy(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ OverrideRenderingPolicy[] m128535a() {
        return new OverrideRenderingPolicy[]{f163248d, f163249e, f163250f};
    }

    public static OverrideRenderingPolicy valueOf(String str) {
        return (OverrideRenderingPolicy) Enum.valueOf(OverrideRenderingPolicy.class, str);
    }

    public static OverrideRenderingPolicy[] values() {
        return (OverrideRenderingPolicy[]) f163251g.clone();
    }
}
