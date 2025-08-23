package p306i1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PathParser.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, m122960d2 = {"Li1/g;", "", "<init>", "()V", "", "pathData", "Ljava/util/ArrayList;", "Li1/e;", "Lkotlin/collections/ArrayList;", "nodes", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "[F", "nodeData", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i1.g */
/* loaded from: classes.dex */
public final class C33476g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public float[] nodeData = new float[64];

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ ArrayList m99322b(C33476g c33476g, String str, ArrayList arrayList, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            arrayList = new ArrayList();
        }
        return c33476g.m99323a(str, arrayList);
    }

    @NotNull
    /* renamed from: a */
    public final ArrayList<AbstractC33474e> m99323a(@NotNull String pathData, @NotNull ArrayList<AbstractC33474e> nodes) {
        int i14;
        char cCharAt;
        int i15;
        int length = pathData.length();
        int i16 = 0;
        while (i16 < length && Intrinsics.m123814i(pathData.charAt(i16), 32) <= 0) {
            i16++;
        }
        while (length > i16 && Intrinsics.m123814i(pathData.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i17 = 0;
        while (i16 < length) {
            while (true) {
                i14 = i16 + 1;
                cCharAt = pathData.charAt(i16);
                int i18 = cCharAt | ' ';
                if ((i18 - 97) * (i18 - 122) <= 0 && i18 != 101) {
                    break;
                }
                if (i14 >= length) {
                    cCharAt = 0;
                    break;
                }
                i16 = i14;
            }
            if (cCharAt != 0) {
                if ((cCharAt | ' ') != 122) {
                    i17 = 0;
                    while (true) {
                        if (i14 >= length || Intrinsics.m123814i(pathData.charAt(i14), 32) > 0) {
                            long jM99210a = C33470a.m99210a(pathData, i14, length);
                            i15 = (int) (jM99210a >>> 32);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM99210a & 4294967295L));
                            if (!Float.isNaN(fIntBitsToFloat)) {
                                float[] fArr = this.nodeData;
                                int i19 = i17 + 1;
                                fArr[i17] = fIntBitsToFloat;
                                if (i19 >= fArr.length) {
                                    float[] fArr2 = new float[i19 * 2];
                                    this.nodeData = fArr2;
                                    ArraysKt___ArraysJvmKt.m123151i(fArr, fArr2, 0, 0, fArr.length);
                                }
                                i17 = i19;
                            }
                            while (i15 < length && pathData.charAt(i15) == ',') {
                                i15++;
                            }
                            if (i15 >= length || Float.isNaN(fIntBitsToFloat)) {
                                break;
                            }
                            i14 = i15;
                        } else {
                            i14++;
                        }
                    }
                    i14 = i15;
                }
                C33475f.m99319a(cCharAt, nodes, this.nodeData, i17);
            }
            i16 = i14;
        }
        return nodes;
    }
}
