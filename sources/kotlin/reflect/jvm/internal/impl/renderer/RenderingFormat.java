package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DescriptorRenderer.kt */
/* loaded from: classes11.dex */
public abstract class RenderingFormat {

    /* renamed from: d */
    public static final RenderingFormat f163263d = new RenderingFormat("PLAIN", 0) { // from class: kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat.b
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat
        @NotNull
        /* renamed from: b */
        public String mo128539b(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return string;
        }
    };

    /* renamed from: e */
    public static final RenderingFormat f163264e = new RenderingFormat("HTML", 1) { // from class: kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat.a
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat
        @NotNull
        /* renamed from: b */
        public String mo128539b(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return C41405k.m130407J(C41405k.m130407J(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };

    /* renamed from: f */
    public static final /* synthetic */ RenderingFormat[] f163265f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f163266g;

    static {
        RenderingFormat[] renderingFormatArrM128538a = m128538a();
        f163265f = renderingFormatArrM128538a;
        f163266g = EnumEntriesKt.m123683a(renderingFormatArrM128538a);
    }

    public /* synthetic */ RenderingFormat(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14);
    }

    /* renamed from: a */
    public static final /* synthetic */ RenderingFormat[] m128538a() {
        return new RenderingFormat[]{f163263d, f163264e};
    }

    public static RenderingFormat valueOf(String str) {
        return (RenderingFormat) Enum.valueOf(RenderingFormat.class, str);
    }

    public static RenderingFormat[] values() {
        return (RenderingFormat[]) f163265f.clone();
    }

    @NotNull
    /* renamed from: b */
    public abstract String mo128539b(@NotNull String str);

    public RenderingFormat(String str, int i14) {
    }
}
