package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontMatcher.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m122960d2 = {"Lc2/x;", "", "<init>", "()V", "", "Lc2/m;", "fontList", "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lc2/d0;I)Ljava/util/List;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.x */
/* loaded from: classes.dex */
public final class C7422x {
    @NotNull
    /* renamed from: a */
    public final List<InterfaceC7400m> m31183a(@NotNull List<? extends InterfaceC7400m> fontList, @NotNull FontWeight fontWeight, int fontStyle) {
        ArrayList arrayList = new ArrayList(fontList.size());
        int size = fontList.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC7400m interfaceC7400m = fontList.get(i15);
            InterfaceC7400m interfaceC7400m2 = interfaceC7400m;
            if (Intrinsics.m123810e(interfaceC7400m2.getWeight(), fontWeight) && C7423y.m31189f(interfaceC7400m2.getStyle(), fontStyle)) {
                arrayList.add(interfaceC7400m);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(fontList.size());
        int size2 = fontList.size();
        for (int i16 = 0; i16 < size2; i16++) {
            InterfaceC7400m interfaceC7400m3 = fontList.get(i16);
            if (C7423y.m31189f(interfaceC7400m3.getStyle(), fontStyle)) {
                arrayList2.add(interfaceC7400m3);
            }
        }
        if (!arrayList2.isEmpty()) {
            fontList = arrayList2;
        }
        List<? extends InterfaceC7400m> list = fontList;
        FontWeight.Companion companion = FontWeight.INSTANCE;
        FontWeight fontWeight2 = null;
        if (fontWeight.compareTo(companion.m31080f()) < 0) {
            int size3 = list.size();
            FontWeight fontWeight3 = null;
            int i17 = 0;
            while (true) {
                if (i17 >= size3) {
                    break;
                }
                FontWeight weight = list.get(i17).getWeight();
                if (weight.compareTo(fontWeight) >= 0) {
                    if (weight.compareTo(fontWeight) <= 0) {
                        fontWeight3 = weight;
                        fontWeight2 = fontWeight3;
                        break;
                    }
                    if (fontWeight3 == null || weight.compareTo(fontWeight3) < 0) {
                        fontWeight3 = weight;
                    }
                } else if (fontWeight2 == null || weight.compareTo(fontWeight2) > 0) {
                    fontWeight2 = weight;
                }
                i17++;
            }
            if (fontWeight2 != null) {
                fontWeight3 = fontWeight2;
            }
            ArrayList arrayList3 = new ArrayList(list.size());
            int size4 = list.size();
            while (i14 < size4) {
                InterfaceC7400m interfaceC7400m4 = list.get(i14);
                if (Intrinsics.m123810e(interfaceC7400m4.getWeight(), fontWeight3)) {
                    arrayList3.add(interfaceC7400m4);
                }
                i14++;
            }
            return arrayList3;
        }
        if (fontWeight.compareTo(companion.m31081g()) > 0) {
            int size5 = list.size();
            FontWeight fontWeight4 = null;
            int i18 = 0;
            while (true) {
                if (i18 >= size5) {
                    break;
                }
                FontWeight weight2 = list.get(i18).getWeight();
                if (weight2.compareTo(fontWeight) >= 0) {
                    if (weight2.compareTo(fontWeight) <= 0) {
                        fontWeight4 = weight2;
                        fontWeight2 = fontWeight4;
                        break;
                    }
                    if (fontWeight4 == null || weight2.compareTo(fontWeight4) < 0) {
                        fontWeight4 = weight2;
                    }
                } else if (fontWeight2 == null || weight2.compareTo(fontWeight2) > 0) {
                    fontWeight2 = weight2;
                }
                i18++;
            }
            if (fontWeight4 == null) {
                fontWeight4 = fontWeight2;
            }
            ArrayList arrayList4 = new ArrayList(list.size());
            int size6 = list.size();
            while (i14 < size6) {
                InterfaceC7400m interfaceC7400m5 = list.get(i14);
                if (Intrinsics.m123810e(interfaceC7400m5.getWeight(), fontWeight4)) {
                    arrayList4.add(interfaceC7400m5);
                }
                i14++;
            }
            return arrayList4;
        }
        FontWeight fontWeightM31081g = companion.m31081g();
        int size7 = list.size();
        FontWeight fontWeight5 = null;
        FontWeight fontWeight6 = null;
        int i19 = 0;
        while (true) {
            if (i19 >= size7) {
                break;
            }
            FontWeight weight3 = list.get(i19).getWeight();
            if (fontWeightM31081g == null || weight3.compareTo(fontWeightM31081g) <= 0) {
                if (weight3.compareTo(fontWeight) >= 0) {
                    if (weight3.compareTo(fontWeight) <= 0) {
                        fontWeight5 = weight3;
                        fontWeight6 = fontWeight5;
                        break;
                    }
                    if (fontWeight6 == null || weight3.compareTo(fontWeight6) < 0) {
                        fontWeight6 = weight3;
                    }
                } else if (fontWeight5 == null || weight3.compareTo(fontWeight5) > 0) {
                    fontWeight5 = weight3;
                }
            }
            i19++;
        }
        if (fontWeight6 != null) {
            fontWeight5 = fontWeight6;
        }
        ArrayList arrayList5 = new ArrayList(list.size());
        int size8 = list.size();
        for (int i24 = 0; i24 < size8; i24++) {
            InterfaceC7400m interfaceC7400m6 = list.get(i24);
            if (Intrinsics.m123810e(interfaceC7400m6.getWeight(), fontWeight5)) {
                arrayList5.add(interfaceC7400m6);
            }
        }
        if (arrayList5.isEmpty()) {
            FontWeight fontWeightM31081g2 = FontWeight.INSTANCE.m31081g();
            int size9 = list.size();
            FontWeight fontWeight7 = null;
            int i25 = 0;
            while (true) {
                if (i25 >= size9) {
                    break;
                }
                FontWeight weight4 = list.get(i25).getWeight();
                if (fontWeightM31081g2 == null || weight4.compareTo(fontWeightM31081g2) >= 0) {
                    if (weight4.compareTo(fontWeight) >= 0) {
                        if (weight4.compareTo(fontWeight) <= 0) {
                            fontWeight2 = weight4;
                            fontWeight7 = fontWeight2;
                            break;
                        }
                        if (fontWeight7 == null || weight4.compareTo(fontWeight7) < 0) {
                            fontWeight7 = weight4;
                        }
                    } else if (fontWeight2 == null || weight4.compareTo(fontWeight2) > 0) {
                        fontWeight2 = weight4;
                    }
                }
                i25++;
            }
            if (fontWeight7 != null) {
                fontWeight2 = fontWeight7;
            }
            arrayList5 = new ArrayList(list.size());
            int size10 = list.size();
            while (i14 < size10) {
                InterfaceC7400m interfaceC7400m7 = list.get(i14);
                if (Intrinsics.m123810e(interfaceC7400m7.getWeight(), fontWeight2)) {
                    arrayList5.add(interfaceC7400m7);
                }
                i14++;
            }
        }
        return arrayList5;
    }
}
