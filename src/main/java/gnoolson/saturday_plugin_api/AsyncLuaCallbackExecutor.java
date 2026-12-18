package gnoolson.saturday_plugin_api;

import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public interface AsyncLuaCallbackExecutor {

    Varargs execute(LuaFunction callback, LuaValue... args);

}
