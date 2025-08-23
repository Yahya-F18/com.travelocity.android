package com.affirm.android;

/* loaded from: classes12.dex */
public enum AffirmLogoType {
    AFFIRM_DISPLAY_TYPE_LOGO(0),
    AFFIRM_DISPLAY_TYPE_TEXT(1),
    AFFIRM_DISPLAY_TYPE_SYMBOL(2),
    AFFIRM_DISPLAY_TYPE_SYMBOL_HOLLOW(3);

    private static final String LOGO = "logo";
    private static final String SYMBOL = "symbol";
    private static final String TEXT = "text";
    private int ordinal;

    /* renamed from: com.affirm.android.AffirmLogoType$1 */
    public static /* synthetic */ class C85491 {
        static final /* synthetic */ int[] $SwitchMap$com$affirm$android$AffirmColor;
        static final /* synthetic */ int[] $SwitchMap$com$affirm$android$AffirmLogoType;

        static {
            int[] iArr = new int[AffirmColor.values().length];
            $SwitchMap$com$affirm$android$AffirmColor = iArr;
            try {
                iArr[AffirmColor.AFFIRM_COLOR_TYPE_BLUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$affirm$android$AffirmColor[AffirmColor.AFFIRM_COLOR_TYPE_BLUE_BLACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[AffirmLogoType.values().length];
            $SwitchMap$com$affirm$android$AffirmLogoType = iArr2;
            try {
                iArr2[AffirmLogoType.AFFIRM_DISPLAY_TYPE_LOGO.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$affirm$android$AffirmLogoType[AffirmLogoType.AFFIRM_DISPLAY_TYPE_SYMBOL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$affirm$android$AffirmLogoType[AffirmLogoType.AFFIRM_DISPLAY_TYPE_SYMBOL_HOLLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$affirm$android$AffirmLogoType[AffirmLogoType.AFFIRM_DISPLAY_TYPE_TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    AffirmLogoType(int i14) {
        this.ordinal = i14;
    }

    public static AffirmLogoType getAffirmLogoType(int i14) {
        for (AffirmLogoType affirmLogoType : values()) {
            if (affirmLogoType.ordinal == i14) {
                return affirmLogoType;
            }
        }
        return AFFIRM_DISPLAY_TYPE_TEXT;
    }

    public int getDrawableRes(AffirmColor affirmColor) {
        int i14 = C85491.$SwitchMap$com$affirm$android$AffirmColor[affirmColor.ordinal()];
        if (i14 == 1 || i14 == 2) {
            int i15 = C85491.$SwitchMap$com$affirm$android$AffirmLogoType[ordinal()];
            return i15 != 1 ? (i15 == 2 || i15 == 3) ? C8555R.drawable.affirm_blue_black_hollow_circle_transparent_bg : C8555R.drawable.affirm_blue_black_logo_transparent_bg : C8555R.drawable.affirm_blue_black_logo_transparent_bg;
        }
        int i16 = C85491.$SwitchMap$com$affirm$android$AffirmLogoType[ordinal()];
        return i16 != 1 ? (i16 == 2 || i16 == 3) ? C8555R.drawable.affirm_black_hollow_circle_transparent_bg : C8555R.drawable.affirm_black_logo_transparent_bg : C8555R.drawable.affirm_black_logo_transparent_bg;
    }

    public int getOrdinal() {
        return this.ordinal;
    }

    public String getType() {
        int i14 = C85491.$SwitchMap$com$affirm$android$AffirmLogoType[ordinal()];
        return (i14 == 2 || i14 == 3) ? SYMBOL : i14 != 4 ? LOGO : "text";
    }
}
