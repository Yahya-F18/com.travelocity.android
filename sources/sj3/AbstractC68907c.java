package sj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34821j;
import java.io.Serializable;
import kj3.AbstractC40607m;

/* compiled from: PolymorphicTypeValidator.java */
/* renamed from: sj3.c */
/* loaded from: classes10.dex */
public abstract class AbstractC68907c implements Serializable {
    private static final long serialVersionUID = 1;

    /* compiled from: PolymorphicTypeValidator.java */
    /* renamed from: sj3.c$a */
    public static abstract class a extends AbstractC68907c implements Serializable {
        private static final long serialVersionUID = 1;
    }

    /* compiled from: PolymorphicTypeValidator.java */
    /* renamed from: sj3.c$b */
    public enum b {
        ALLOWED,
        DENIED,
        INDETERMINATE
    }

    /* renamed from: a */
    public abstract b mo215277a(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j);

    /* renamed from: b */
    public abstract b mo215278b(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, String str) throws JsonMappingException;

    /* renamed from: c */
    public abstract b mo215279c(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2) throws JsonMappingException;
}
