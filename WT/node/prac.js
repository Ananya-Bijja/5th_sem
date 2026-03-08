const path=require("path");
console.log(path.dirname(__filename));
console.log(path.basename(__filename));
console.log(path.extname(__filename));
const joinpath=path.join("/users","documents","node","projects");
console.log(joinpath);
const resolvepath=path.resolve("users","documents","node","projects");

const normalizepath=path.normalize("/user/..documents/../node/projects");
console.log(normalizepath);

const info=path.parse("user/local/text/data.txt");
console.log(info)